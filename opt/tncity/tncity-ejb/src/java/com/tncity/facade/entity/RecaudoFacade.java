/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.facade.entity;

/**
 *
 * @author guiovanny
 */
import com.sun.xml.ws.security.opt.impl.util.SOAPUtil;
import com.tncity.config.ParamFacade;
import com.tncity.config.pojoaux.PagosInteligentesEnvioPago;
import com.tncity.config.pojoaux.ParametrosRecaudo;
import com.tncity.config.pojoaux.PasarelasPagosConfig;
import com.tncity.config.pojoaux.PayzendConfig;
import com.tncity.config.pojoaux.TelefoniaConfig;
import com.tncity.config.pojoaux.TnPagosConfig;
import com.tncity.facade.general.AbstractFacade;
import com.tncity.jpa.graphic.Recaudos.PieRecaudos;
import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Ciudad;
import com.tncity.jpa.pojo.Cuenta;
import com.tncity.jpa.pojo.Cuentamovimiento;
import com.tncity.jpa.pojo.Departamentoestado;
import com.tncity.jpa.pojo.Moneda;
import com.tncity.jpa.pojo.Pais;
import com.tncity.jpa.pojo.Pasarelapago;
import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Promociones;
import java.util.List;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Transacciones;
import com.tncity.jpa.pojo.Usuario;
import com.tncity.jpa.pojoaux.PayzendPost;
import com.tncity.jpa.pojoaux.PplPojo;
import com.tncity.jpa.pojoaux.TelefoniaJson;
import com.tncity.jpa.pojoaux.TelefoniaManager;
import com.tncity.telefonia.client.Datosrecarga;
import com.tncity.util.CadenaCifrado;
import static com.tncity.util.HashUtil.md5;
import com.tncity.util.JsonUtil;
import com.tncity.util.UrlContent;
import https.pagosinteligentes.MainWebServicesV2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.ejb.EJB;

import javax.ejb.Stateless;
import javax.net.ssl.HttpsURLConnection;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.core.MediaType;
import javax.xml.ws.WebServiceRef;
import org.hibernate.impl.SessionImpl;

@Stateless
public class RecaudoFacade extends AbstractFacade<Recaudo> {

    @WebServiceRef(wsdlLocation = "META-INF/wsdl/ecommerce.pagosinteligentes.com/webservices/mainwebservicesV2.asmx.wsdl")
    private MainWebServicesV2 service;

    public static final String ESTADO_PENDIENTEPAGO = "PENDIENTE PAGO";
    public static final String ESTADO_RECHAZADO = "RECHAZADO";
    public static final String ESTADO_ANULADO = "ANULADO";
    public static final String ESTADO_VALIDO = "VALIDO";

    public static final String MEDIO_ELECTRONICO = "3";
    public static final String PASARELA_SUPERGIROS = "2";
    public static final String PASARELA_PAGO = "1";
    public static final String ESTABLECIMIENTO = "PRINCIPAL";
    public static final String ESTADO_MOVIMIENTO = "VALIDO";
    public static final String TIPO_MOVIMIENTO = "SALIDA";
    public static final String OBSERVACION_MOVIMIENTO = "Movimiento De Salida";
    public static final String OBSERVACION_ANULACION = "Ninguna";
    public static final String OBSERVACION_ADICIONAL = "Ninguna";

    public static final String PATH = "Ninguno";
    public static final long idbenefactor = 1;
    public static final String OBSERVACION_RECAUDO = "Registro De Recaudo Sistema Tn Pago";
    public static final String OBSERVACION_PAGO = "Registro Desde El Web Service Tn Pagos Pagos Inteligentes";

    public static final String CONTRASEÑA_PASARELA_PAGOS = "1234";
    public static final Integer idpagos = 26;

    public static final String tdoc = "CEDULA";
    public static final String ip = "190.8.176.75";

    @EJB
    PersonaFacade personaFacade;
    @EJB
    ParamFacade paramFacade;

    @EJB
    BeneficiarioFacade beneficiarioFacade;

    @EJB
    CiudadFacade ciudadFacade;

    @EJB
    DepartamentoestadoFacade departamentoFacade;

    @EJB
    PaisFacade paisFacade;

    @EJB
    MonedaFacade monedaFacade;

    @EJB
    TransaccionesFacade transaccionesFacade;

    @EJB
    BenefactorFacade benefactorFacade;

    @EJB
    CuentaFacade cuentaFacade;

    @EJB
    MovimientosFacade movimientosFacade;

    @EJB
    PasarelaPagoFacade pasarelapagoFacade;

    @EJB
    PromocionesFacade promocionesFacade;

    List<Pasarelapago> lispasarelas = new ArrayList<>();

    public List<Pasarelapago> getLispasarelas() {
        return lispasarelas;
    }

    public void setLispasarelas(List<Pasarelapago> lispasarelas) {
        this.lispasarelas = lispasarelas;
    }

    @PersistenceUnit
    private EntityManagerFactory emf;

    @Override
    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public RecaudoFacade() {
        super(Recaudo.class);
    }

    @Override
    protected String[] attrsQueryLight() {
        String[] attrs = {"idrecaudo", "valor", "estado", "medioRecaudo", "log",
            "createdAt", "checkTelefoniaAt", "idbenefactor", "idbeneficiario"};
        return attrs;
    }

    @Override
    protected String[] attrFullTextCriteria() {
        String[] attrs = {"idbenefactor", "idbeneficiario"};
        return attrs;
    }

    @Override
    protected Recaudo parseObject(Object[] o) {

        Recaudo b = new Recaudo();
        b.setIdrecaudo((Long) o[1]);

        b.setIdbenefactor(new Benefactor((Long) o[5]));
        b.setIdbeneficiario(new Beneficiario((Long) o[5]));

        b.setValor((Double) o[4]);
        b.setEstado((String) o[4]);
        //b.setMedioRecaudo((String) o[4]);
        b.setLog((String) o[4]);
        b.setCreatedAt(new Date());
        b.setCheckTelefoniaAt(new Date());

        return b;

    }

    @Override
    public void delete(Object idrecaudo, StringBuilder err) {
        deleteGeneral(idrecaudo, err);
    }

    @Override
    public void create(Recaudo obj, StringBuilder err) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void edit(Recaudo obj, StringBuilder err) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Recaudo findByNumRecaudo(Integer idrecaudo) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Recaudo listByRecaudo() {

        String hql = "SELECT persona.nombres as nombre,persona.apellidos,persona.numdocumento,"
                + "beneficiario.parentesco,recaudo.idrecaudo,\n"
                + "recaudo.valor,recaudo.estado,recaudo.medio_recaudo,\n"
                + "recaudo.log,\n"
                + "beneficiario.td,beneficiario.pin,beneficiario.nombres_apellidos as beneficiario\n"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario";
        return objectFromHQL(hql);
    }

    public long countBuscar(String valbusq) {
        String sql = "SELECT COUNT(recaudo.idrecaudo)"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "	WHERE to_tsvector(persona.nombres||' '||persona.apellidos||' '||persona.numdocumento ||' '|| beneficiario.nombres_apellidos\n"
                + "||' '|| recaudo.idrecaudo)@@to_tsquery('" + valbusq.replaceAll(" ", "&") + "') \n";
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Recaudo> buscarFullText(String valBusq, int first, int maxRegLista) {

        String sql
                = "SELECT "
                + "recaudo.idrecaudo,"
                + "persona.nombres ,"
                + "persona.apellidos ,"
                + "persona.numdocumento as numero_documento,"
                + "beneficiario.parentesco,"
                + "recaudo.valor,"
                + "recaudo.estado,"
                + "recaudo.medio_recaudo,\n"
                + "recaudo.log,\n"
                + "beneficiario.td,"
                + "beneficiario.pin,"
                + "beneficiario.nombres_apellidos as nombre_beneficiario\n"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE to_tsvector(persona.nombres||' '||persona.apellidos||' '||persona.numdocumento ||' '|| beneficiario.nombres_apellidos\n"
                + "||' '|| recaudo.idrecaudo)@@to_tsquery('" + valBusq.replaceAll(" ", "&") + "') "
                + "ORDER BY persona.idpersona DESC";

        List<Recaudo> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Recaudo r = new Recaudo(new Long(o[0].toString()));
            r.setIdbenefactor(new Benefactor());
            r.getIdbenefactor().setIdpersona(new Persona());
            r.getIdbenefactor().getIdpersona().setNombres(o[1].toString());
            r.getIdbenefactor().getIdpersona().setApellidos(o[2].toString());
            r.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[3].toString()));
            //r.getIdbenefactor().setParentesco(o[4].toString());

            r.setValor(new Double(o[5].toString()));
            r.setEstado(o[6].toString());
            //r.setMedioRecaudo(o[7].toString());
            r.setLog(o[8].toString());

            r.setIdbeneficiario(new Beneficiario());
            r.getIdbeneficiario().setIdpersona(new Persona());
            r.getIdbeneficiario().setTd(o[9].toString());
            r.getIdbeneficiario().setPin(o[10].toString());
            r.getIdbeneficiario().setNombresApellidos(o[11].toString());

            lstR.add(r);
        }

        return lstR;
    }

    public void recargarInpec(Long idbenefactor, String tdoc, String docben, String telrec, String valor, String ciudad, String ip, String idpasarela) {

        System.out.println("recarga inpec " + idbenefactor + " " + tdoc + " " + docben + " " + telrec + " " + valor + " " + ciudad + " " + ip + " " + idpasarela);

        StringBuilder err = new StringBuilder();
        //Consultando PPL
        // TelefoniaManager benef = beneficiarioFacade.TeleManagerbyIdBene(new BigInteger(docben), tdoc);
        TelefoniaJson benef = consultarPpl(tdoc, docben, err);
        //TODO: validar beneficiario
//        if (!validarTelefoniaManager(benef, err)) {
//            return;
//        }
        //TODO: Validar si es por TNPagos que halla saldo suficiente

        String nombenef = benef.getLastname();

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            //1. Registrar beneficiarop
            Beneficiario beneficiario = registrarBeneficiario(docben, benef, idbenefactor, nombenef, tdoc, sess);
            beneficiario.getIdbeneficiario();
            //2. Registrar recaudd
            Benefactor benefactor = benefactorFacade.findByNumID(idbenefactor);
            Recaudo recaudo = registrarRecaudo(idbenefactor, beneficiario.getIdbeneficiario(), valor, benef, ip, telrec, sess);

            //TODO: 4. Si el medio de pago es TNpagos (SubDistribuidor) : Registrar movimiento de salida, Syncronizar la cuenta
            Cuenta cuenta = cuentaFacade.findByCuentaId(idbenefactor);
            if (cuenta != null) {

                registrarMovientoSalidaBen(cuenta, recaudo, valor, sess);

                syncCuenta(idbenefactor, cuenta, recaudo, valor, sess, err);
            }

            //TODO . Enviar SMS
            // enviarSms(err);
            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

    }

    public Recaudo ObtenerRecaudoById(Long idbenefactor, String tdoc, String docben, String telrec, String valor) {

        String hql = " SELECT R "
                + " FROM   Recaudo R \n"
                + " WHERE R.estado ='PENDIENTE PAGO'\n"
                + " AND R.idbenefactor = " + idbenefactor + " \n"
                + " AND R.telefonosms = '" + telrec + "'\n"
                + " AND R.tokenWtnpagos IS  NULL\n"
                + " AND R.valor = " + valor + ""
                + " ORDER BY R.createdAt DESC "
                + "LIMIT 1,0";
        System.out.println("obtener recaudo by id recaudo " + hql);
        return objectFromHQL(hql);

    }

    private boolean validarTelefoniaManager(TelefoniaJson benef, StringBuilder err) {

        Beneficiario beneficiario = beneficiarioFacade.findByNumID(benef.getCedula());

        if (beneficiario == null) {
            err.append("El beneficiario no se encuentra en nuestros registros !");
            return false;
        }

        return true;
    }

    private Benefactor registrarBenefactor(
            String nombres,
            String apellidos,
            String tipodocumento,
            String doctobenefactor,
            String telefonosms,
            String ciudad,
            String correo
    ) {

        StringBuilder err = new StringBuilder();

        boolean activo = true;
        boolean cambiar = true;
        String contra = "Ctemporal123#";
        Benefactor b = benefactorFacade.findByCedula(new BigInteger(doctobenefactor));
        beginTransaction();
        try {
            SessionImpl sess = getSess();
            Persona p = personaFacade.findByNumDocumento(new BigInteger(doctobenefactor));

            Ciudad c = ciudadFacade.findIDCiudad(ciudad);

            //Guardando persona
            if (p == null) {
                p = new Persona();
                p.setNombres(nombres);
                p.setApellidos(apellidos);
                p.setTipodocumento(tipodocumento);
                p.setNumdocumento(new BigInteger(doctobenefactor));
                p.setNumTelefono(new Long(telefonosms));
                p.setNumTelefono2(new Long(telefonosms));
                p.setEmail(correo);
                p.setIdciudad(new Ciudad(c.getIdciudad()));
                p.setUpdatedAt(new Date());
                p.setCreatedAt(new Date());
                sess.save(p);

            }

            //Guardando benefactor
            if (b == null) {
                b = new Benefactor();
                b.setIdpersona(new Persona(p.getIdpersona()));
                b.setUpdatedAt(new Date());
                b.setUsername(correo);
                b.setConstrasena(md5(contra));
                b.setIsActivo(true);
                b.setIsCambiarcontrasena(true);
                b.setIdusuarioUpdated(new Usuario(UsuarioFacade.USUARIO_SYS));

                sess.save(b);
            }
            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

        return b;
    }

    private Beneficiario registrarBeneficiariopasarela(
            String docben, TelefoniaJson benef, Long idbenefactor, String nombenef, String tdoc
    ) {

        StringBuilder err = new StringBuilder();

        Beneficiario b = beneficiarioFacade.findByNumDoc(benef.getCedula());

        Benefactor benefactor = benefactorFacade.findByNumDocumentoD(idbenefactor);
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            if (b == null) {
                b = new Beneficiario();
                b.setIdusuarioUpdated(new Usuario(UsuarioFacade.USUARIO_SYS));
                b.setIdpersona(benefactor.getIdpersona());
                b.setPin(benef.getCedula());
                b.setTd(tdoc);
                b.setNombresApellidos(nombenef);
                b.setUpdatedAt(new Date());
                sess.save(b);
            }

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

        return b;
    }

    private Beneficiario registrarBeneficiario(String docben, TelefoniaJson benef, Long idbenefactor, String nombenef, String tdoc, SessionImpl sess) {
        Beneficiario b = beneficiarioFacade.findByNumDoc(benef.getCedula());

        Benefactor benefactor = benefactorFacade.findByNumID(idbenefactor);

        if (b == null) {
            b = new Beneficiario();
            b.setIdusuarioUpdated(new Usuario(UsuarioFacade.USUARIO_SYS));
            b.setIdpersona(benefactor.getIdpersona());
            b.setPin(benef.getCedula());
            b.setTd(tdoc);
            b.setNombresApellidos(nombenef);
            b.setUpdatedAt(new Date());
            sess.save(b);
        }
        return b;
    }

    private Recaudo registrarRecaudo(Long idbenefactor, Long idbeneficiario, String valor, TelefoniaJson benef, String ip, String telrec, SessionImpl sess) {
        String vcomison = "3.0";
        System.out.println("registro recaudo " + idbenefactor + " " + idbeneficiario + " " + valor + " " + benef.getCedula() + " " + telrec);

        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class);
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        System.out.println("pasarela dia " + pasarela.getIdpasarela());
        String pasareladia = "" + pasarela.getIdpasarela();
        String city = benef.getTariffgroupname().toUpperCase();

        double vvalor = Double.parseDouble(valor);

        Pasarelapago pasa = pasarelapagoFacade.getDatosPasarela(pasareladia);

        Double nvalor = vvalor + pasa.getComision();

        Recaudo r = new Recaudo();

        r.setIdbenefactor(new Benefactor(idbenefactor));
        r.setIdbeneficiario(new Beneficiario(idbeneficiario));
        r.setValor(new Double(valor));
        r.setEstado(RecaudoFacade.ESTADO_PENDIENTEPAGO);
        r.setLog(ip);
        r.setCreatedAt(new Date());
        r.setCheckTelefoniaAt(new Date());
        r.setEstablecimiento(RecaudoFacade.ESTABLECIMIENTO);
        r.setCodPago("0");
        r.setTokenWtnpagos("NULL");
        r.setIdpasarela(new Pasarelapago(new Integer(RecaudoFacade.PASARELA_PAGO)));
        r.setPasareladia(pasareladia);
        r.setValorcomision(new Double(nvalor));
        r.setTelefonosms(telrec);
        r.setCiudad(city);
        r.setNumtransaccion("PENDING");
        r.setObservacion(RecaudoFacade.OBSERVACION_PAGO);
        r.setObservacionAdicional(RecaudoFacade.OBSERVACION_ADICIONAL);

        sess.save(r);

        System.out.println("datos inset " + r.getIdbenefactor() + " " + r.getIdbeneficiario() + " " + r.getValor() + " "
                + r.getEstado() + " " + r.getLog() + " " + r.getCreatedAt() + " " + r.getCheckTelefoniaAt() + " "
                + r.getEstablecimiento() + " " + r.getCodPago() + " " + r.getTokenWtnpagos() + " " + r.getIdpasarela() + " "
                + r.getTelefonosms() + " " + r.getCiudad() + " " + r.getObservacion() + " " + r.getObservacionAdicional());
        return r;
    }

    private Recaudo registrarRecaudoPasarela(Long idbenefactor, Long idbeneficiario, String valor, TelefoniaJson benef, String ip, String telrec) {

        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class);
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);
        String city = benef.getTariffgroupname().toUpperCase();
        System.out.println("pasarela dia " + pasarela.getIdpasarela());

        StringBuilder err = new StringBuilder();

        Recaudo r = new Recaudo();

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            r.setIdbenefactor(new Benefactor(idbenefactor));
            r.setIdbeneficiario(new Beneficiario(idbeneficiario));
            r.setValor(new Double(valor));
            r.setEstado(RecaudoFacade.ESTADO_PENDIENTEPAGO);
            r.setLog(ip);
            r.setCreatedAt(new Date());
            r.setCheckTelefoniaAt(new Date());
            r.setEstablecimiento(RecaudoFacade.ESTABLECIMIENTO);
            r.setCodPago("0");
            r.setTokenWtnpagos("NULL");
            r.setIdpasarela(new Pasarelapago(new Integer(RecaudoFacade.MEDIO_ELECTRONICO)));
            r.setTelefonosms(telrec);
            r.setCiudad(city);
            r.setObservacion(RecaudoFacade.OBSERVACION_PAGO);
            r.setObservacionAdicional(RecaudoFacade.OBSERVACION_ADICIONAL);

            sess.save(r);

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

        return r;
    }

    private Recaudo registrarOtroRecaudo(Long idbenefactor, Long idbeneficiario, String valor, TelefoniaJson benef, String ip, String codigotransaccion) {

        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class);
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        StringBuilder err = new StringBuilder();

        Recaudo r = new Recaudo();

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            r.setIdbenefactor(new Benefactor(idbenefactor));
            r.setIdbeneficiario(new Beneficiario(idbeneficiario));
            r.setCodPago("0");

            PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

            System.out.println("pasarela dia " + pasarela.getIdpasarela());

            r.setIdpasarela(new Pasarelapago(new Integer(RecaudoFacade.MEDIO_ELECTRONICO)));

            r.setValor(new Double(valor));
            r.setEstado(RecaudoFacade.ESTADO_PENDIENTEPAGO);
            r.setCiudad(benef.getTariffgroupname());
            r.setLog(ip);
            r.setObservacion(RecaudoFacade.OBSERVACION_PAGO);
            r.setObservacionAdicional(RecaudoFacade.OBSERVACION_ADICIONAL);
            r.setEstablecimiento(RecaudoFacade.ESTABLECIMIENTO);
            r.setCreatedAt(new Date());
            r.setCheckTelefoniaAt(new Date());
            r.setPasareladia("3");
            r.setValorcomision(new Double(0));
            r.setNumtransaccion(codigotransaccion);
            sess.save(r);

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

        return r;
    }

    public List<Recaudo> Recaudoconfirmacion(long idrecaudo) {
        Integer maxRegLista = 25;
        String sql
                = "SELECT "
                + "recaudo.idrecaudo,"
                + "persona.nombres ,"
                + "persona.apellidos ,"
                + "persona.numdocumento as numero_documento,"
                + "recaudo.valor,"
                + "recaudo.estado,"
                + "recaudo.medio_recaudo,\n"
                + "recaudo.log,\n"
                + "beneficiario.td,"
                + "beneficiario.pin,"
                + "beneficiario.nombres_apellidos as nombre_beneficiario\n"
                + " FROM recaudo\n"
                + "  join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + " join persona on benefactor.idpersona = persona.idpersona\n"
                + " join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + " WHERE recaudo.idrecaudo = '" + idrecaudo + "' ";

        System.out.println("SQL : " + sql);

        return findList(sql);

    }

    public ParametrosRecaudo recargar(String urlString, ParametrosRecaudo obj) {
        try {

            String POST_PARAMS = "monto=" + obj.getMonto() + "&origen=" + obj.getOrigen() + ""
                    + "&destino=" + obj.getDestino() + "&epc=" + obj.getEpc() + "&ip=" + obj.getIp() + "&fuente=" + obj.getFuente() + "";
            // String POST_PARAMS = "{\"monto\":\"50000\",\"origen\":\"88888\",\"destino\":\"40337\",\"epc\":\"Bogota\",\"ip\":\"192.168.0.2\",\"fuente\":\"47987\"}";
            System.out.println("parametros recaudo" + POST_PARAMS);
            int connectTimeout = 1000;
            HttpURLConnection postConnection = null;

            URL objurl = new URL(urlString);
            postConnection = (HttpURLConnection) objurl.openConnection();
            postConnection.setConnectTimeout(connectTimeout);

            postConnection.setUseCaches(false);
            postConnection.setDoOutput(true);

            postConnection.setRequestMethod(HttpMethod.GET);

            postConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            postConnection.setRequestProperty("charset", "utf-8");
            postConnection.setRequestProperty("Accept", MediaType.APPLICATION_XML);
            postConnection.setRequestProperty("connection", "Keep-Alive");
            postConnection.connect();

            OutputStream os = postConnection.getOutputStream();
            os.write(POST_PARAMS.getBytes());
            os.flush();
            //os.close();
            int responseCode = postConnection.getResponseCode();
            System.out.println("POST Response Code :  " + responseCode);
            System.out.println("POST Response Message : " + postConnection.getResponseMessage());

            if (responseCode != HttpURLConnection.HTTP_CREATED) { //su ccess
                BufferedReader in = new BufferedReader(new InputStreamReader(
                        postConnection.getInputStream()));
                String inputLine;
                StringBuffer response = new StringBuffer();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
                // print result

                System.out.println("Respuesta del Servidor : " + response.toString());

                ParametrosRecaudo res = JsonUtil.jsonToObject(response.toString(), ParametrosRecaudo.class);

                return res;

            } else {
                System.out.println("POST NOT WORKED");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }

    public List<Recaudo> listByRecaudo(Integer idrecaudod) {
        Integer maxRegLista = 25;

        String hql = "SELECT B"
                + " FROM recaudo B "
                + " WHERE B.idrecaudo=" + idrecaudod;
        return findList(hql);

    }

    public Recaudo RecaudoPasarelaId(Integer idrecaudod) {
        Integer maxRegLista = 25;

        System.out.println("id recaudo devueluta" + idrecaudod);

        String hql = "SELECT B"
                + " FROM Recaudo B "
                + " WHERE B.idrecaudo=" + idrecaudod;
        System.out.println("recaudo pasarela " + hql);
        return objectFromHQL(hql);

    }

    private Cuentamovimiento registrarMovientoSalidaBen(Cuenta cuenta, Recaudo recaudo, String valor, SessionImpl sess) {
        System.out.println("registrar cuenta" + cuenta + recaudo + valor);
        Cuentamovimiento cm = new Cuentamovimiento();

        cm.setValor(new Double(valor));
        cm.setTipo(RecaudoFacade.TIPO_MOVIMIENTO);
        cm.setObservaciones(RecaudoFacade.OBSERVACION_MOVIMIENTO);
        cm.setObservacionesAnulacion(RecaudoFacade.OBSERVACION_ANULACION);
        cm.setEstado(RecaudoFacade.ESTADO_MOVIMIENTO);
        cm.setPathAdjunto(RecaudoFacade.PATH);
        cm.setIdusuarioCreated(new Usuario(UsuarioFacade.USUARIO_SYS));
        cm.setIdusuarioUpdated(new Usuario(UsuarioFacade.USUARIO_SYS));
        cm.setCreatedAt(new Date());
        cm.setUpdatedAt(new Date());
        cm.setIdcuenta(new Cuenta(cuenta.getIdcuenta()));
        cm.setIdrecaudo(new Recaudo(recaudo.getIdrecaudo()));

        sess.save(cm);

        return cm;
    }

    private void syncCuenta(Long idbenefactor, Cuenta cuenta, Recaudo recaudo, String valor, SessionImpl sess, StringBuilder err) {

        Double saldo = movimientosFacade.SaldoCuentaId(idbenefactor);
        Double salidas = movimientosFacade.SaldoCuentaIdSALIDA(idbenefactor);
        Double entradas = movimientosFacade.SaldoCuentaIdENTRADA(idbenefactor);

        cuentaFacade.actualizarcuenta(cuenta, idbenefactor, saldo, salidas, entradas, sess, err);
    }

    public String recuperainformacion(Long idbenefactor, String tdoc, String docben, String telrec, String valor, String ciudad) {
        String Datos = idbenefactor + tdoc + docben + telrec + valor + ciudad;
        return Datos;
    }

    public TelefoniaJson consultarPpl(String tdoc, String docben, StringBuilder err) {

        //TODO CONSULTAR PPL con STIVEN
        TelefoniaJson ppl = beneficiarioFacade.TeleManagerbyIdBene(docben, tdoc, err);

        return ppl;
    }

    public TelefoniaJson consultarPPLDOC(String docben, StringBuilder err) {

        //TODO CONSULTAR PPL con STIVEN
        TelefoniaJson ppl = beneficiarioFacade.consultabyCedula(new BigInteger(docben), err);
        System.out.println("idpllrta " + ppl.getId());
        return ppl;
    }

    public List ListarFirstRecaudo() {
        List<Recaudo> recaudo = new ArrayList<>();
        return recaudo;
    }

    public String ValidarRecargaInpec(String idbenef,
            String tdoc,
            String cedulaPPL,
            String telrec,
            String valor) {

        System.out.println(" " + idbenef + " "
                + tdoc + " "
                + cedulaPPL + " "
                + telrec + " "
                + valor);
        String url = "";

        StringBuilder err = new StringBuilder();

        String error_mensaje = "";

        TelefoniaJson benefi = consultarPPLDOC(cedulaPPL, err);

        Beneficiario benef = beneficiarioFacade.findByNumDoc(cedulaPPL);

        long idbenefactor = Long.parseLong(idbenef);

        Benefactor f = benefactorFacade.findByNumID(idbenefactor);

        Ciudad c = ciudadFacade.findCiudadID(f.getIdpersona().getIdciudad());
        Departamentoestado d = departamentoFacade.findDepartamentoID(c.getIddepartamento());

        Pais p = paisFacade.findPaisID(d.getIdpais());

        System.out.println("pais id " + p.getIdpais());

        Moneda m = monedaFacade.findMonedaID(p.getIdpais());

        String tdocbenefactor = f.getIdpersona().getTipodocumento();

        String tdben = "";
        if (tdocbenefactor == "CEDULA") {
            tdben = "cc";
        }
        if (tdocbenefactor == "CEDULA EXTRANGERIA") {
            tdben = "ce";
        }
        if (tdocbenefactor == "PASAPORTE") {
            tdben = "pp";
        }

        boolean pagoefectivo = false;

        Recaudo r = ActProcesoRecaudo(idbenefactor,
                benef.getIdbeneficiario(),
                tdoc,
                cedulaPPL,
                telrec,
                valor);

        Long idrecaudo = r.getIdrecaudo();

        PagosInteligentesEnvioPago epago = paramFacade.getParamFromCache(PagosInteligentesEnvioPago.class);

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        Recaudo pd = Pasareladeldia("" + idrecaudo);
        double vvalor = Double.parseDouble(valor);

        Pasarelapago pasa = pasarelapagoFacade.getDatosPasarela("3");

        Double porvalor = vvalor + pasa.getComision();

        long vrecarga = (new Double(porvalor)).longValue();
        String rec = "" + porvalor;

        // Recaudo pd = Pasareladeldia("" + idrecaudo);
        TnPagosConfig tc = paramFacade.getParamFromCache(TnPagosConfig.class);

        String urlretorno = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + ":" + tc.getPuerto() + "/tncity-war/faces/app-familiar/admin/recaudo/recaudo5_1.xhtml";
        System.out.println("url retorno  " + urlretorno);
        System.out.println("telefono recarga " + telrec);
        https.pagosinteligentes.PaymentInfo pay = new https.pagosinteligentes.PaymentInfo();

        pay.setAcID(13013);
        pay.setReference1("" + idrecaudo);
        pay.setReference2(cedulaPPL);
        pay.setReference3("" + f.getIdpersona().getNumdocumento());
        pay.setAmount(vrecarga);
        pay.setDescription(OBSERVACION_RECAUDO);
        pay.setTax(0);
        pay.setBDev(0);
        pay.setMerchantOption1("11");
        pay.setMerchantOption2(telrec);
        pay.setMerchantOption3(urlretorno + "?idrecaudo_=" + codificar("" + idrecaudo));

        pay.setFirstName(f.getIdpersona().getNombres());
        pay.setLastName(f.getIdpersona().getApellidos());
        pay.setMobile("" + f.getIdpersona().getNumTelefono());
        pay.setPhone("" + f.getIdpersona().getNumTelefono2());
        pay.setEmail(f.getIdpersona().getEmail());
        pay.setRegion(p.getNombre());
        pay.setCity(c.getNombre());
        pay.setAddress(f.getIdpersona().getDireccion());
        pay.setCountry(p.getIso2().toLowerCase());
        pay.setReturnURL(urlretorno + "?idrecaudo_=" + codificar("" + idrecaudo));
        pay.setIdNumber("" + f.getIdpersona().getNumdocumento());
        pay.setIdType(tdben);
        pay.setEnableCard(true);
        pay.setEnableCash(true);
        pay.setEnablePSE(true);
        pay.setSourceId("1");
        pay.setCurrency(m.getCodeiso4217().toLowerCase());
        pay.setAccountPassword(CONTRASEÑA_PASARELA_PAGOS);
        pay.setLanguage("es");

        generateToken(pay);

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = "UPDATE recaudo "
                    + "    SET    token_wtnpagos ='" + generateToken(pay) + "',"
                    + "           observacion ='" + RecaudoFacade.OBSERVACION_RECAUDO + "',"
                    + "        created_at=now() "
                    + " WHERE idrecaudo=" + idrecaudo;
            System.out.println("actual ben " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }

        endTransaction();
        url = epago.getProtocolo().toLowerCase() + "://" + epago.getHost() + "?&Token=" + generateToken(pay);

        return url;

    }

    public String RealizarRecarga(String cedulaPPL, String idbenefactor, String telrec, String valor, String codigotransaccion, String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje) {

        StringBuilder err = new StringBuilder();
        String idbenef = "";
        String error_mensaje = "";
        //  Recaudo r = consultarecaudo(idrecaudo);
        TelefoniaJson benefi = consultarPpl(tdoc, cedulaPPL, err);

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);
        Beneficiario benef = beneficiarioFacade.findByNumDoc(cedulaPPL);
        idbenef = benefi.getId();
        long benefactorid = Long.parseLong(idbenefactor);

        Recaudo r = ActProcesoRecaudo(benefactorid,
                benef.getIdbeneficiario(),
                tdoc,
                cedulaPPL,
                telrec,
                valor);

        Long idrecaudo = r.getIdrecaudo();

        ParametrosRecaudo p = procesarrecaudoserv(idbenefactor, valor, benefi, codigotransaccion, "" + idrecaudo);

        Transacciones t = transaccionesFacade.findByrecaudoId("" + idrecaudo);
        if (t == null) {

            transaccionesFacade.creartransaccion(
                    "" + idrecaudo,
                    p.getId(),
                    codigotransaccion,
                    formaPago,
                    franquicia,
                    descripcion,
                    Referencia1,
                    fechaPago,
                    reciboPago,
                    codigo,
                    mensaje
            );

            String codrec = p.getId();

            actualisarrecaudo("" + idrecaudo, codrec, Referencia1);

            transaccionesFacade.emviosms(idbenefactor,
                    "" + benef.getIdbeneficiario(),
                    "" + idrecaudo,
                    cedulaPPL,
                    tdoc,
                    telrec,
                    valor);
            error_mensaje = "Transaccion Terminada";

        } else {
            error_mensaje = "Hubo un error por favor verifique y vuelva a intenterlo";
        }

        return error_mensaje;
    }

    public Recaudo ActProcesoRecaudo(Long idbenefactor, Long idbeneficiario, String tdoc, String cedulaPPL, String telrec,
            String valor) {

        String hql = "SELECT R"
                + " FROM Recaudo R "
                + " WHERE R.idbenefactor = " + idbenefactor + ""
                + " AND R.idbeneficiario =  " + idbeneficiario + ""
                + " AND R.valor = " + valor + " "
                + " AND R.estado = 'PENDIENTE PAGO' "
                + " AND R.idpasarela = 1 "
                + " ORDER BY R.createdAt DESC "
                + " LIMIT 1";
        System.out.println("rta consulta " + hql);
        return objectFromHQL(hql);

    }

    public Recaudo consultarecaudo(String idrecaudo) {

        String hql = "SELECT B"
                + " FROM Recaudo B "
                + " WHERE B.idrecaudo =" + idrecaudo;
        return objectFromHQL(hql);

    }

    private ParametrosRecaudo ProcesarOtroRecWeb(String idbenefactor, String valor, TelefoniaJson benef, String codigotransaccion, String idrecaudo) {

        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class);
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        Benefactor lst = benefactorFacade.findByNumID(new Long(idbenefactor));
        Recaudo m = consultarecaudo(idrecaudo);
        //3. Recargar
        ParametrosRecaudo pr = new ParametrosRecaudo();

        pr.setFuente(" Web Services Otros Medios : " + lst.getIdpersona().getNombres() + " " + lst.getIdpersona().getApellidos());//persona o identificación de quien esta haciendo la recarga.
        pr.setIp(m.getLog());//ip del servidor de aplicación, donde esta su servidor
        pr.setDestino(benef.getCedula());// Es el id del pin del interno.
        pr.setEpc(benef.getTariffgroupname()); //establecimiento donde esta el interno. 
        pr.setMonto(new Double(valor));//Es el valor a recargar en el pin del interno.
        pr.setOrigen(new Long(codigotransaccion));// Es la factura, el recibo o id que envía su aplicación.

        return recargar(url2, pr);

    }

    private ParametrosRecaudo procesarrecaudoserv(String idbenefactor, String valor, TelefoniaJson benef, String codigotransaccion, String idrecaudo) {

        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class);
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        Benefactor lst = benefactorFacade.findByNumID(new Long(idbenefactor));
        Recaudo m = consultarecaudo(idrecaudo);
        //3. Recargar
        ParametrosRecaudo pr = new ParametrosRecaudo();

        pr.setFuente(lst.getIdpersona().getNombres() + " " + lst.getIdpersona().getApellidos());//persona o identificación de quien esta haciendo la recarga.
        pr.setIp(m.getLog());//ip del servidor de aplicación, donde esta su servidor
        pr.setDestino(benef.getCedula());// Es el id del pin del interno.
        pr.setEpc(benef.getTariffgroupname()); //establecimiento donde esta el interno. 
        pr.setMonto(new Double(valor));//Es el valor a recargar en el pin del interno.
        pr.setOrigen(new Long(codigotransaccion));// Es la factura, el recibo o id que envía su aplicación.

        return recargar(url2, pr);

    }

    public void actualisarrecaudo(String idrecaudo, String codrec, String Referencia1) {
        StringBuilder error = new StringBuilder();
        beginTransaction();
        SessionImpl sess = getSess();

        try {

            String sql = " Update  recaudo "
                    + "SET cod_pago = '" + codrec + "' ,"
                    + "establecimiento = '" + Referencia1 + "' ,"
                    + "estado = 'VALIDO' "
                    + "  WHERE idrecaudo = " + idrecaudo;

            sess.createSQLQuery(sql).executeUpdate();

        } catch (Exception e) {
            error.append("FALLA: actualisando recaudos: ").append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }

        endTransaction();

    }

    public Recaudo Pasareladeldia(String idrecaudo) {

        String hql = "SELECT C "
                + "  FROM Recaudo C "
                + " WHERE idrecaudo = '" + idrecaudo + "'";
        System.out.println("recaudo dia " + hql);
        return objectFromHQL(hql);

    }

    public Recaudo Pasareladeldiad(Long recaudo) {

        String hql = "SELECT C "
                + "  FROM Recaudo C "
                + " WHERE idrecaudo = '" + recaudo + "'";

        return objectFromHQL(hql);

    }

    public String RegistrarDetallesPago(Benefactor benefactor,
            Beneficiario beneficiario,
            Recaudo recaudo,
            String pin,
            String td,
            String telefonosms,
            String valor,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje
    ) {
        String idbenef = "";
        StringBuilder err = new StringBuilder();

        String error_mensaje = "";
        //  Recaudo r = consultarecaudo(idrecaudo);
        TelefoniaJson benefi = consultarPpl(td, pin, err);
        idbenef = benefi.getId();
        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        Recaudo c = Pasareladeldiad(recaudo.getIdrecaudo());

        String idbenefactor = "" + benefactor.getIdbenefactor();
        String idrecaudo = "" + recaudo.getIdrecaudo();
        ParametrosRecaudo p = procesarrecaudoserv(idbenefactor, valor, benefi, codigotransaccion, idrecaudo);

        Transacciones t = transaccionesFacade.findByrecaudoId(idrecaudo);
        if (t == null) {

            transaccionesFacade.creartransaccion(
                    idrecaudo,
                    p.getId(),
                    codigotransaccion,
                    formaPago,
                    franquicia,
                    descripcion,
                    Referencia1,
                    fechaPago,
                    reciboPago,
                    codigo,
                    mensaje
            );

            String codrec = p.getId();

            actualisarrecaudo(idrecaudo, codrec, Referencia1);
//envio mensaje de texto
            transaccionesFacade.emviosms(idbenefactor,
                    p.getId(),
                    idrecaudo,
                    pin,
                    td,
                    telefonosms,
                    valor);
            error_mensaje = "Transaccion Terminada";

        } else {
            error_mensaje = "Hubo un error por favor verifique y vuelva a intenterlo";
        }

        return error_mensaje;
    }

    public String RegistrarOtroDetallesPago(Benefactor benefactor,
            Beneficiario beneficiario,
            Recaudo recaudo,
            String cedulaPPL,
            String valor,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje
    ) {

        StringBuilder err = new StringBuilder();
        String idbenef = "";
        String error_mensaje = "";
        //  Recaudo r = consultarecaudo(idrecaudo);
        TelefoniaJson benefi = consultarPPLDOC(cedulaPPL, err);

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);
        idbenef = benefi.getId();
        Recaudo c = Pasareladeldiad(recaudo.getIdrecaudo());

        String idbenefactor = "" + benefactor.getIdbenefactor();
        String idrecaudo = "" + recaudo.getIdrecaudo();
        System.out.println("codigo mensaje " + codigo + " Alerta : " + mensaje);

        if (codigo.equals("532")) {

            AnularRecaudo(idrecaudo, codigotransaccion);

            Transacciones pt = transaccionesFacade.findByrecaudoId(idrecaudo);
            if (pt == null) {

                transaccionesFacade.creartransaccion(
                        idrecaudo,
                        "",
                        codigotransaccion,
                        formaPago,
                        franquicia,
                        descripcion,
                        Referencia1,
                        fechaPago,
                        reciboPago,
                        codigo,
                        mensaje
                );
            }

            error_mensaje = "Alerta: " + codigo + " " + mensaje;
        }

        if (codigo.equals("426")) {

            Transacciones p = transaccionesFacade.findByrecaudoId(idrecaudo);
            if (p == null) {

                transaccionesFacade.creartransaccion(
                        idrecaudo,
                        "",
                        codigotransaccion,
                        formaPago,
                        franquicia,
                        descripcion,
                        Referencia1,
                        fechaPago,
                        reciboPago,
                        codigo,
                        mensaje
                );

                String codrec = "426 Referencia no valida";

                ActualisaRefNoValida(idrecaudo, codrec, Referencia1, codigotransaccion);

            }

            error_mensaje = "Alerta: " + codigo + " " + mensaje;

        }

        if (codigo.equals("000")) {
            ParametrosRecaudo p = ProcesarOtroRecWeb(idbenefactor, valor, benefi, codigotransaccion, idrecaudo);

            Transacciones t = transaccionesFacade.findByrecaudoId(idrecaudo);
            if (t == null) {

                transaccionesFacade.creartransaccion(
                        idrecaudo,
                        p.getId(),
                        codigotransaccion,
                        formaPago,
                        franquicia,
                        descripcion,
                        Referencia1,
                        fechaPago,
                        reciboPago,
                        codigo,
                        mensaje
                );

                String codrec = p.getId();

                actualisarrecaudo(idrecaudo, codrec, Referencia1);

                error_mensaje = "Transaccion Terminada! Codigo 000 Exitoso";

            }

        }

        return error_mensaje;
    }

    public void AnularRecaudo(String idrecaudo, String codigotransaccion) {

        StringBuilder err = new StringBuilder();
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = " UPDATE recaudo set "
                    + "estado = 'ANULADO', "
                    + "numtransaccion = '" + codigotransaccion + "' "
                    + "where  idrecaudo = " + idrecaudo + "";
            System.out.println("anular " + sql);

            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public void abortarRecaudo(Long idrecaudo) {

        StringBuilder err = new StringBuilder();
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sqld = "UPDATE cuentamovimiento set estado = 'ANULADO' ,observaciones_anulacion = 'Anulada por Problemas de Coneccion...' where idrecaudo = " + idrecaudo + "";
            sess.createSQLQuery(sqld).executeUpdate();

            String sql = " UPDATE recaudo set estado = 'RECHAZADO',observacion_adicional = 'Anulada por Problemas de Coneccion...' where  idrecaudo = " + idrecaudo + "";
            System.out.println("abortar " + sql);

            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public Recaudo findIdRecaudo(Long id, String tdoc, String numdoc, String telrec, String valor) {

        String hql = " SELECT R "
                + " FROM   Recaudo R \n"
                + " WHERE R.estado ='PENDIENTE PAGO'\n"
                + " AND R.idbenefactor = " + id + " \n"
                + " AND R.telefonosms = '" + telrec + "'\n"
                + " AND R.tokenWtnpagos IS  NULL\n"
                + " AND R.valor = " + valor + ""
                + " ORDER BY R.createdAt DESC "
                + "LIMIT 1";
        System.out.println("recaudo " + hql);
        return objectFromHQL(hql);
    }

    public Recaudo validabeneficiarios(Long benefactor) {

        String sql = "SELECT * "
                + "  FROM Recaudo AS R "
                + " join benefactor AS B on R.idbenefactor = B.idbenefactor"
                + " join persona AS P on B.idpersona = P.idpersona"
                + " WHERE B.idbenefactor ='" + benefactor + "' AND R.estado = 'PENDIENTE PAGO'";
        System.out.println("idbenefactor" + sql);
        return objectFromSQL(sql);
    }

    public String codificar(String valor) {
        String codificar = CadenaCifrado.base64Encode(valor);

        return codificar;
    }

    public String decodificar(String valor) {
        String decidificar = CadenaCifrado.base64Decode(valor);
        System.out.println("decodificca " + decidificar);
        return decidificar;
    }

    public Recaudo ConsultarRecaudo(String Reference3, String Amount) {
        String hql = "SELECT R FROM Recaudo R WHERE R.idrecaudo='" + Reference3 + "'";

        System.out.println("consulat del recaudo " + hql);
        return objectFromHQL(hql);

    }

    private ParametrosRecaudo ProcesarRecaudowebtnpagos(Benefactor benefactor, String valor, TelefoniaJson benef, String codigotransaccion, String Reference1) {
        System.out.println("PARAMETROS RECARGA " + benefactor.getIdbenefactor() + valor + benef.getCedula() + codigotransaccion + Reference1);
        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class
        );
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        Benefactor lst = benefactorFacade.findByNumDocumentoD(idbenefactor);
        Recaudo m = consultarecaudo(Reference1);
        //3. Recargar
        ParametrosRecaudo pr = new ParametrosRecaudo();

        pr.setFuente(lst.getIdpersona().getNombres() + " " + lst.getIdpersona().getApellidos());//persona o identificación de quien esta haciendo la recarga.
        pr.setIp(m.getLog());//ip del servidor de aplicación, donde esta su servidor
        pr.setDestino(benef.getCedula());// Es el id del pin del interno.
        pr.setEpc(benef.getTariffgroupname()); //establecimiento donde esta el interno. 
        pr.setMonto(new Double(valor));//Es el valor a recargar en el pin del interno.
        pr.setOrigen(new Long(codigotransaccion));// Es la factura, el recibo o id que envía su aplicación.

        return recargar(url2, pr);

    }

    private ParametrosRecaudo ProcesarRecaudowebtnpagosd(Benefactor benefactor, double valor, TelefoniaJson benef, String codigotransaccion, String Reference1, String Reference3) {
        System.out.println("PARAMETROS RECARGA " + benefactor.getIdbenefactor() + valor + benef.getCedula() + codigotransaccion + Reference1);
        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class
        );
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";
        double mrecarga = 0;
        Benefactor lst = benefactorFacade.findByNumDocumentoD(new Long(Reference3));
        lst.getPrimerarecarga();

        Recaudo m = consultarecaudo(Reference1);
        //3. Recargar
        ParametrosRecaudo pr = new ParametrosRecaudo();

        pr.setFuente("Recarga desde Web Service Tn Pagos. ");//persona o identificación de quien esta haciendo la recarga.
        pr.setIp(m.getLog());//ip del servidor de aplicación, donde esta su servidor
        pr.setDestino(benef.getCedula());// Es el id del pin del interno.
        pr.setEpc(benef.getTariffgroupname()); //establecimiento donde esta el interno. 
        pr.setMonto(valor);//Es el valor a recargar en el pin del interno.
        pr.setOrigen(new Long(codigotransaccion));// Es la factura, el recibo o id que envía su aplicación.

        return recargar(url2, pr);

    }

    public void ActualisarRecaudoTnpagos(String idrecaudo, String codrec, String Referencia1, String codigotransaccion) {
        StringBuilder error = new StringBuilder();
        beginTransaction();
        SessionImpl sess = getSess();

        try {

            String sql = " Update  recaudo "
                    + "SET cod_pago = '" + codrec + "' ,"
                    + "establecimiento = '" + Referencia1 + "' ,"
                    + "estado = 'VALIDO', "
                    + "numtransaccion = '" + codigotransaccion + "' "
                    + "  WHERE idrecaudo = " + idrecaudo;
            System.out.println("act recaudo" + sql);
            sess.createSQLQuery(sql).executeUpdate();

        } catch (Exception e) {
            error.append("FALLA: actualisando recaudos: ").append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }

        endTransaction();

    }

    private String generateToken(https.pagosinteligentes.PaymentInfo paymentInfo) {
        // Note that the injected javax.xml.ws.Service reference as well as port objects are not thread safe.
        // If the calling of port operations may lead to race condition some synchronization is required.
        https.pagosinteligentes.MainWebServicesV2Soap port = service.getMainWebServicesV2Soap();

        System.out.println("token " + port.generateToken(paymentInfo));
        return port.generateToken(paymentInfo);
    }

    public String getConnectionStatus() {
        String conStatus = null;
        try {

            URL u = new URL("https://ecommerce.pagosinteligentes.com/webservices/mainwebservicesV2.asmx");
            HttpsURLConnection huc = (HttpsURLConnection) u.openConnection();
            huc.connect();
            conStatus = "Online";
        } catch (Exception e) {
            conStatus = "Offline";
        }
        System.out.println("conexion " + conStatus);
        return conStatus;
    }

    /// pagos inteligentes ws con efective
    public TelefoniaJson consPplDocPagos(String docben) {
        TelefoniaJson rta = new TelefoniaJson();
        TelefoniaJson ppl = beneficiarioFacade.consultabyIdBene(new BigInteger(docben));

        if (ppl == null) {

            rta.setCedula("No Encontrada");
            rta.setLastname("Persona Privada de La Libertad No encontrada");
            rta.setStatus("Error 404");
            rta.setTariffgroupname("Bogota");
            return rta;
        }

        rta.setCedula(ppl.getCedula());
        rta.setLastname(ppl.getLastname());
        rta.setStatus(ppl.getStatus());
        rta.setTariffgroupname(ppl.getTariffgroupname());
        return rta;

    }

    public String OtroMedioRecargaInpecPagos(String cedulaPPL,
            String ciudad,
            String valor,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje) {

        String city = ciudad.toUpperCase();
        String error_mensaje = " ";
        StringBuilder err = new StringBuilder();
        String nombenef = "";
        String docben = "";

        String men = mensaje.replaceAll("[^\\p{ASCII}]", "");

        Ciudad ciud = ciudadFacade.consultarPPLCIUDAD(city, err);

        int iTest = Integer.parseInt(valor);

        if (iTest < 20000) {
            error_mensaje = "El monto de la recarga debe ser mayor de $ 20000";
        } else {
            TelefoniaJson benef = consultarPPLDOC(cedulaPPL, err);

            if (benef == null) {
                error_mensaje = "El registro correspondiente al número de identificación ingresado no se encuentra ,Por favor verifique y vuelva a intentarlo";

            } else {

                nombenef = benef.getLastname();
                docben = benef.getCedula();

                //2. Registrar beneficiaro
                Beneficiario rbeneficiario = registrarBeneficiariopasarela(docben, benef, idbenefactor, nombenef, tdoc);

                rbeneficiario.getIdbeneficiario();

                //3. Registrar recaudo
                Benefactor benefactor = benefactorFacade.findByNumID(idbenefactor);
                Integer idbeneficiarios = (int) (long) rbeneficiario.getIdbeneficiario();
                Beneficiario beneficiario = beneficiarioFacade.findByNumIDBen(idbeneficiarios);

                Recaudo recaudo = registrarOtroRecaudo(benefactor.getIdbenefactor(), rbeneficiario.getIdbeneficiario(), valor, benef, ip, codigotransaccion);

                //TODO: 3. Registrar los detalles del pago
                error_mensaje = RegistrarOtroDetallesPago(
                        benefactor,
                        beneficiario,
                        recaudo,
                        cedulaPPL,
                        valor,
                        codigotransaccion,
                        formaPago,
                        franquicia,
                        descripcion,
                        Referencia1,
                        fechaPago,
                        reciboPago,
                        codigo,
                        men);

            }

        }
        return error_mensaje;
    }
    /// pagos inteligentes ws con tn Pagos

    public String generarrecaudo(
            String Reference1,
            String Reference2,
            String Reference3,
            String Amount,
            String Description,
            String MerchantOption2,
            String City,
            String IdType,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje) {

        RecargaTnPagos(
                Reference1,
                Reference2,
                Reference3,
                Amount,
                Description,
                MerchantOption2,
                City,
                IdType,
                codigotransaccion,
                formaPago,
                franquicia,
                descripcion,
                Referencia1,
                fechaPago,
                reciboPago,
                codigo,
                mensaje);

        return mensaje;

    }

    public String RecargaTnPagos(
            String Reference1,
            String Reference2,
            String Reference3,
            String Amount,
            String Description,
            String MerchantOption2,
            String City,
            String IdType,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje) {

        String city = City.toUpperCase();
        String error_mensaje = " ";
        String alert = "";
        StringBuilder err = new StringBuilder();
        String nombenef = "";
        String docben = "";
        String idbenef = "";
        double vrecargar = 0;
          double trecargar = 0;
        String men = mensaje.replaceAll("[^\\p{ASCII}]", "");

        Ciudad ciud = ciudadFacade.consultarPPLCIUDAD(city, err);

        int Test = Integer.parseInt(Amount);

        if (Test < 20000) {
            error_mensaje = "El monto de la recarga debe ser minimo de $ 20000 ";
        } else {
            TelefoniaJson benef = consultarPPLDOC(Reference2, err);

            if (benef == null) {
                error_mensaje = "El registro correspondiente al número de identificación ingresado no se encuentra ,Por favor verifique y vuelva a intentarlo";

            } else {

                if (codigo.equals("532")) {
                    Benefactor b = benefactorFacade.findBenefactorByCedula(Reference3);
                    AnularRecaudo(Reference1, codigotransaccion);
                    benefactorFacade.actualizarbenefactor(b.getIdbenefactor());
                    Transacciones pt = transaccionesFacade.findByrecaudoId(Reference1);
                    if (pt == null) {

                        transaccionesFacade.creartransaccion(
                                Reference1,
                                "",
                                codigotransaccion,
                                formaPago,
                                franquicia,
                                descripcion,
                                Referencia1,
                                fechaPago,
                                reciboPago,
                                codigo,
                                men
                        );
                    }

                    error_mensaje = "Alerta:  Transaccion Terminada, " + codigo + " " + men;
                }

                if (codigo.equals("426")) {
                    System.out.println("referencia no valida entro -----");
                    Transacciones p = transaccionesFacade.findByrecaudoId(Reference1);
                    if (p == null) {

                        transaccionesFacade.creartransaccion(
                                Reference1,
                                "",
                                codigotransaccion,
                                formaPago,
                                franquicia,
                                descripcion,
                                Reference3,
                                fechaPago,
                                reciboPago,
                                codigo,
                                mensaje
                        );

                        String codrec = "426 Referencia no valida";
                        ActualisaRefNoValida(Reference1, codrec, Reference3, codigotransaccion);
                        Benefactor b = benefactorFacade.findBenefactorByCedula(Reference3);
                        benefactorFacade.actualizarbenefactor(b.getIdbenefactor());
                    }
                    error_mensaje = "Alerta:  Transaccion Terminada, " + codigo + " " + men;

                }

                if (codigo.equals("000")) {

                    nombenef = benef.getLastname();
                    docben = benef.getCedula();
                    idbenef = benef.getId();
                    //2. Registrar beneficiaro
                    long ref3 = Long.parseLong(Reference3);
                    Beneficiario rbeneficiario = registrarBeneficiariopasarela(docben, benef, ref3, nombenef, tdoc);

                    rbeneficiario.getIdbeneficiario();

                    //3. Registrar recaudo
                    Benefactor benefactor = benefactorFacade.findByNumDocumentoD(ref3);
                    Integer idbeneficiarios = (int) (long) rbeneficiario.getIdbeneficiario();
                    Beneficiario beneficiario = beneficiarioFacade.findByNumIDBen(idbeneficiarios);

                    Integer pasa = 3;

                    Pasarelapago vc = pasarelapagoFacade.PasarelaNombre(pasa);

                    double valor = Double.parseDouble(Amount);

                    Double monto = valor - vc.getComision();

                    String can = monto + "";
                    System.out.println("valor recarga " + can);
                    Recaudo r = ConsultarRecaudo(Reference1, can);

                    String estrecaudo = r.getEstado();

                    Double valorcomision = r.getValorcomision();

                    double vneto = Double.parseDouble(Amount);

                    Double valorrec = vneto - valorcomision;
                    String recarga = "" + valorrec;
                    System.out.println("valor recarga " + recarga);
                    // estado recaudo valido
                    if (estrecaudo != "VALIDO") {

                        //TODO: 3. Registrar los detalles del pago
                        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class
                        );

                        Recaudo c = Pasareladeldia(Reference1);
                        double firstrecarga = 0;
                        double opromo = 0;

                        if (benefactor.getPrimerarecarga() == true) {
                            System.out.println("primera recarga");
                            firstrecarga = promocionesFacade.primerarecarga(Reference1, Reference3, r.getValor(), err);

                        } else {
                            System.out.println("otras promociones recarga");

                            opromo = promocionesFacade.otraspromociones(Reference1, Reference3, r.getValor(), err);
                        }
                      
                        trecargar = firstrecarga + opromo;
                        System.out.println("totla recargar " +  trecargar);
                        if (trecargar == 0) {
                            vrecargar = r.getValor();
                        } else {
                            vrecargar = trecargar;
                        }

                        System.out.println("valor a recargar al familiar " + vrecargar);
                        //  ParametrosRecaudo p = ProcesarRecaudowebtnpagosd(benefactor, vrecargar, benef, codigotransaccion, Reference1, Reference3);

                        Transacciones pt = transaccionesFacade.findByrecaudoId(Reference1);

                        if (pt == null) {

                            transaccionesFacade.creartransaccion(
                                    Reference1,
                                    //p.getId(),
                                    "",
                                    codigotransaccion,
                                    formaPago,
                                    franquicia,
                                    descripcion,
                                    Referencia1,
                                    fechaPago,
                                    reciboPago,
                                    codigo,
                                    men
                            );

                            //String codrec = p.getId();
                            String codrec = "";
                            ActualisarRecaudoTnpagos(Reference1, codrec, Reference3, codigotransaccion);

                            transaccionesFacade.smsteleamigos(
                                    Reference1,
                                    Reference2,
                                    Reference3,
                                    IdType,
                                    MerchantOption2,
                                    r.getValor());

                            alert = "Alerta:  Transaccion Terminada, Codigo 000 Exitosa ";

                        }
                    } else {
                        alert = "Alerta:  Transaccion Terminada, Codigo 000 Exitosa y la transaccion ya existia";
                    }

                    // estado recaudo rechazado
                    if (estrecaudo == "RECHAZADO") {

                        //TODO: 3. Registrar los detalles del pago
                        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class
                        );

                        Recaudo c = Pasareladeldia(Reference3);

                        // ParametrosRecaudo p = ProcesarRecaudowebtnpagos(benefactor, Amount, benef, codigotransaccion, Reference3);
                        Transacciones pt = transaccionesFacade.findByrecaudoId(Reference1);

                        if (pt == null) {

                            transaccionesFacade.acttransaccion(
                                    Reference3,
                                    //p.getId(),
                                    "",
                                    codigotransaccion,
                                    formaPago,
                                    franquicia,
                                    descripcion,
                                    Referencia1,
                                    fechaPago,
                                    reciboPago,
                                    codigo,
                                    men
                            );

                            //  String codrec = p.getId();
                            String codrec = "";

                            ActualisarRecaudoTnpagos(Reference3, codrec, Referencia1, codigotransaccion);

                            transaccionesFacade.smsteleamigos(
                                    Reference1,
                                    Reference2,
                                    Reference3,
                                    IdType,
                                    MerchantOption2,
                                    r.getValor());

                            alert = "Alerta:  Transaccion Terminada, Codigo 000 Exitosa ";

                        }
                    }

                    error_mensaje = alert;
                }

            }

        }
        return error_mensaje;
    }

    /// super giros ws
    public TelefoniaJson consPplDocSuper(String docben) {
        TelefoniaJson rta = new TelefoniaJson();
        TelefoniaJson ppl = beneficiarioFacade.consultabyIdBene(new BigInteger(docben));

        if (ppl == null) {

            rta.setCedula("No Encontrada");
            rta.setLastname("Persona Privada de La Libertad No encontrada");
            rta.setStatus("Error 404");
            rta.setTariffgroupname("Bogota");
            return rta;
        }

        rta.setCedula(ppl.getCedula());
        rta.setLastname(ppl.getLastname());
        rta.setStatus(ppl.getStatus());
        rta.setTariffgroupname(ppl.getTariffgroupname());
        return rta;

    }

    public Recaudo findRecaudobyid(String idrecaudo) {

        String hql = "SELECT b "
                + "  FROM Recaudo b "
                + " WHERE b.idrecaudo='" + idrecaudo + "'";
        System.out.println("id recaudo " + hql);
        return objectFromHQL(hql);
    }

    public List<Recaudo> BenefactorIDPasarela(Integer idpasarela, String attrOrder, String ascDesc) {
        String sql
                = " SELECT recaudo.idbenefactor, persona.idpersona,persona.nombres ,persona.apellidos ,"
                + " persona.numdocumento as numero_documento,"
                + " recaudo.idpasarela"
                + " FROM recaudo "
                + " INNER JOIN benefactor on recaudo.idbenefactor = benefactor.idbenefactor  "
                + " INNER JOIN persona on benefactor.idpersona = persona.idpersona "
                + " INNER JOIN beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario"
                + " WHERE  recaudo.idpasarela = 1 "
                + " GROUP BY (persona.nombres ,persona.apellidos ,persona.numdocumento,"
                + " recaudo.idpasarela,persona.idpersona,recaudo.idbenefactor) "
                + " ORDER BY persona.idpersona DESC";

        List<Recaudo> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Recaudo r = new Recaudo();
            r.setIdbenefactor(new Benefactor(new Long(o[0].toString())));
            r.getIdbenefactor().setIdpersona(new Persona(new Long(o[1].toString())));
            r.getIdbenefactor().getIdpersona().setNombres(o[2].toString());
            r.getIdbenefactor().getIdpersona().setApellidos(o[3].toString());
            r.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[4].toString()));

            r.setIdpasarela(new Pasarelapago(new Integer(o[5].toString())));
            lstR.add(r);
        }

        return lstR;
    }

    public List<Recaudo> ListRecaudos() {
        String hql = " SELECT  t  "
                + " FROM  Recaudo t  "
                + " ORDER BY t.idrecaudo ASC";
        System.out.println(hql);
        return findList(hql);
    }

    public long countBuscarRecaudoId(Integer idbenefactor) {
        String sql = "SELECT "
                + "count(*)"
                + " FROM recaudo  "
                + " INNER JOIN benefactor on recaudo.idbenefactor = benefactor.idbenefactor  "
                + " INNER JOIN persona on benefactor.idpersona = persona.idpersona "
                + " INNER JOIN beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario"
                + " WHERE benefactor.idpersona = '" + idbenefactor + "' ";

        System.out.println("conteo recaudos " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Recaudo> RecaudoIDBenefactor(Integer idbenefactor, String attrOrder, String ascDesc) {
        String sql
                = "SELECT "
                + "recaudo.idrecaudo,"
                + "recaudo.idbenefactor ,"
                + "benefactor.idpersona ,"
                + "persona.nombres ,"
                + "persona.apellidos ,"
                + "persona.numdocumento as numero_documento,"
                + "recaudo.valor,"
                + "recaudo.valorcomision,"
                + "recaudo.estado,"
                + "recaudo.log,\n"
                + "recaudo.idbeneficiario,"
                + "beneficiario.td,"
                + "beneficiario.pin,"
                + "beneficiario.nombres_apellidos as nombre_beneficiario,\n"
                + "recaudo.created_at\n"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + " WHERE benefactor.idpersona = '" + idbenefactor + "' "
                + "ORDER BY recaudo.created_at DESC";

        List<Recaudo> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Recaudo r = new Recaudo(new Long(o[0].toString()));
            r.setIdbenefactor(new Benefactor(new Long(o[1].toString())));
            r.getIdbenefactor().setIdpersona(new Persona(new Long(o[2].toString())));
            r.getIdbenefactor().getIdpersona().setNombres(o[3].toString());
            r.getIdbenefactor().getIdpersona().setApellidos(o[4].toString());
            r.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[5].toString()));
            //r.getIdbenefactor().setParentesco(o[4].toString());

            r.setValor(new Double(o[6].toString()));
            r.setValorcomision(new Double(o[7].toString()));
            r.setEstado(o[8].toString());
            //r.setMedioRecaudo(o[7].toString());
            r.setLog(o[9].toString());

            r.setIdbeneficiario(new Beneficiario(new Long(o[10].toString())));
            r.getIdbeneficiario().setTd(o[11].toString());
            r.getIdbeneficiario().setPin(o[12].toString());
            r.getIdbeneficiario().setNombresApellidos(o[13].toString());

            Timestamp ts = Timestamp.valueOf(o[14].toString());
            r.setCreatedAt(ts);

            lstR.add(r);
        }

        return lstR;
    }

    public List<Recaudo> mostrarDetallesPago(Long idrecaudo) {

        String sql
                = "SELECT "
                + "recaudo.idrecaudo,"
                + "recaudo.idbenefactor ,"
                + "benefactor.idpersona ,"
                + "persona.nombres ,"
                + "persona.apellidos ,"
                + "persona.numdocumento as numero_documento,"
                + "recaudo.valor,"
                + "recaudo.estado,"
                + "recaudo.log,\n"
                + "recaudo.idbeneficiario,"
                + "beneficiario.td,"
                + "beneficiario.pin,"
                + "beneficiario.nombres_apellidos as nombre_beneficiario\n"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE  recaudo.idrecaudo= " + idrecaudo + "  "
                + "ORDER BY  recaudo.idrecaudo DESC";
        System.out.println("fin transaccion lista " + sql);
        List<Recaudo> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Recaudo r = new Recaudo(new Long(o[0].toString()));
            r.setIdbenefactor(new Benefactor(new Long(o[1].toString())));
            r.getIdbenefactor().setIdpersona(new Persona(new Long(o[2].toString())));
            r.getIdbenefactor().getIdpersona().setNombres(o[3].toString());
            r.getIdbenefactor().getIdpersona().setApellidos(o[4].toString());
            r.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[5].toString()));
            //r.getIdbenefactor().setParentesco(o[4].toString());

            r.setValor(new Double(o[6].toString()));
            r.setEstado(o[7].toString());
            //r.setMedioRecaudo(o[7].toString());
            r.setLog(o[8].toString());

            r.setIdbeneficiario(new Beneficiario(new Long(o[9].toString())));
            r.getIdbeneficiario().setTd(o[10].toString());
            r.getIdbeneficiario().setPin(o[11].toString());
            r.getIdbeneficiario().setNombresApellidos(o[12].toString());

            lstR.add(r);
        }

        return lstR;

    }

    public List<Recaudo> findrecaudobyid(String idrecaudo) {

        String sql
                = "SELECT "
                + "recaudo.idrecaudo,"
                + "recaudo.idbenefactor ,"
                + "benefactor.idpersona ,"
                + "persona.nombres ,"
                + "persona.apellidos ,"
                + "persona.numdocumento as numero_documento,"
                + "recaudo.valor,"
                + "recaudo.estado,"
                + "recaudo.log,\n"
                + "recaudo.idbeneficiario,"
                + "beneficiario.td,"
                + "beneficiario.pin,"
                + "beneficiario.nombres_apellidos as nombre_beneficiario\n"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + " WHERE recaudo.idrecaudo = '" + idrecaudo + "' "
                + "ORDER BY persona.idpersona DESC";

        List<Recaudo> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Recaudo r = new Recaudo(new Long(o[0].toString()));
            r.setIdbenefactor(new Benefactor(new Long(o[1].toString())));
            r.getIdbenefactor().setIdpersona(new Persona(new Long(o[2].toString())));
            r.getIdbenefactor().getIdpersona().setNombres(o[3].toString());
            r.getIdbenefactor().getIdpersona().setApellidos(o[4].toString());
            r.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[5].toString()));
            //r.getIdbenefactor().setParentesco(o[4].toString());

            r.setValor(new Double(o[6].toString()));
            r.setEstado(o[7].toString());
            //r.setMedioRecaudo(o[7].toString());
            r.setLog(o[8].toString());

            r.setIdbeneficiario(new Beneficiario(new Long(o[9].toString())));
            r.getIdbeneficiario().setTd(o[10].toString());
            r.getIdbeneficiario().setPin(o[11].toString());
            r.getIdbeneficiario().setNombresApellidos(o[12].toString());

            lstR.add(r);
        }

        return lstR;
    }

    public void ActualisaRefNoValida(String idrecaudo, String codrec, String Referencia1, String codigotransaccion) {
        StringBuilder error = new StringBuilder();
        beginTransaction();
        SessionImpl sess = getSess();

        try {

            String sql = " Update  recaudo "
                    + " SET cod_pago = '" + codrec + "' ,"
                    + " establecimiento = '" + Referencia1 + "' ,"
                    + " estado = 'RECHAZADO' ,"
                    + " numtransaccion = '" + codigotransaccion + "' "
                    + "  WHERE idrecaudo = " + idrecaudo;
            System.out.println("referencia no valida : " + sql);

            sess.createSQLQuery(sql).executeUpdate();

        } catch (Exception e) {
            error.append("FALLA: actualisando recaudos: ").append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }

        endTransaction();

    }

    //obtener la pasarela del dia
    public Integer getPasarelaDia() {

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        System.out.println("id pasarela dia " + pasarela.getIdpasarela());

        return pasarela.getIdpasarela();
    }

    public void recuperapasarelas() {

        lispasarelas = pasarelapagoFacade.PasarelasPago();

    }

    public String getComisionPasarela() {
        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        Pasarelapago pasa = pasarelapagoFacade.getDatosPasarela("" + pasarela.getIdpasarela());

        return "" + pasa.getComision();
    }
    // recaudos por diferentes pasarelas pagos

    public String RecargaPayzend(String idbenef, String tdoc, String cedulaPPL, String telrec, String valor) {

        System.out.println(" " + idbenef + " " + tdoc + " " + cedulaPPL + " " + telrec + " " + valor);

        String url = "";

        StringBuilder err = new StringBuilder();

        String error_mensaje = "";

        TelefoniaJson benefi = consultarPPLDOC(cedulaPPL, err);

        Beneficiario benef = beneficiarioFacade.findByNumDoc(cedulaPPL);

        long idbenefactor = Long.parseLong(idbenef);

        Benefactor f = benefactorFacade.findByNumID(idbenefactor);

        Ciudad c = ciudadFacade.findCiudadID(f.getIdpersona().getIdciudad());
        Departamentoestado d = departamentoFacade.findDepartamentoID(c.getIddepartamento());

        Pais p = paisFacade.findPaisID(d.getIdpais());

        System.out.println("pais id " + p.getIdpais());

        Moneda m = monedaFacade.findMonedaID(p.getIdpais());

        String tdocbenefactor = f.getIdpersona().getTipodocumento();

        String tdben = "";
        if (tdocbenefactor == "CEDULA") {
            tdben = "cc";
        }
        if (tdocbenefactor == "CEDULA EXTRANGERIA") {
            tdben = "ce";
        }
        if (tdocbenefactor == "PASAPORTE") {
            tdben = "pp";
        }

        boolean pagoefectivo = false;

        Recaudo r = ActProcesoRecaudo(idbenefactor,
                benef.getIdbeneficiario(),
                tdoc,
                cedulaPPL,
                telrec,
                valor);

        Long idrecaudo = r.getIdrecaudo();

        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        Recaudo pd = Pasareladeldia("" + idrecaudo);
        double vvalor = Double.parseDouble(valor);

        Pasarelapago pasa = pasarelapagoFacade.getDatosPasarela("4");

        Double porvalor = vvalor + pasa.getComision();

        long vrecarga = (new Double(porvalor)).longValue();
        String rec = "" + porvalor;

        // Recaudo pd = Pasareladeldia("" + idrecaudo);
        TnPagosConfig tc = paramFacade.getParamFromCache(TnPagosConfig.class);

        String urlretorno = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + ":" + tc.getPuerto() + "/tncity-war/faces/app-familiar/admin/recaudo/recaudo5_1.xhtml";

        System.out.println("url retorno  " + urlretorno);

        System.out.println("telefono recarga " + telrec);

        //enviar pago a payzend 
        PayzendConfig pz = paramFacade.getParamFromCache(PayzendConfig.class);
        String urlString = pz.getProtocolo().toLowerCase() + "://" + pz.getHost();
        System.out.println("url payzend " + urlString);

        PayzendPost obj = new PayzendPost();
        obj.setVads_action_mode("INTERACTIVE");
        obj.setVads_amount("20000");
        obj.setVads_ctx_mode("TEST");
        obj.setVads_currency("140");
        obj.setVads_cust_cell_phone("3157371236");
        obj.setVads_cust_email("guiovanny.caro@tncolombia.com.co");
        obj.setVads_cust_first_name("Guiovanny");
        obj.setVads_cust_last_name("Caro");
        obj.setVads_cust_phone("0317512227");
        obj.setVads_page_action("PAYMENT");
        obj.setVads_payment_config("SINGLE");
        obj.setVads_site_id("12345678");

        Date date = new Date();
        String time;

        SimpleDateFormat ft
                = new SimpleDateFormat("yyyyMMddhhmmss");

        System.out.println("Current Date: " + ft.format(date));
        time = ft.format(date);

        obj.setVads_trans_date("" + time);

        obj.setVads_trans_id("rf54hY");
        obj.setVads_ext_info_uno("rf54hY");
        obj.setVads_ext_info_dos("rf54hY");
        obj.setVads_ext_info_tres("rf54hY");
        obj.setVads_ext_info_cuatro("rf54hY");
        obj.setVads_version("V2");
        obj.setSignature("86b2a17b9a5fcefb6c0120c57b25ec86ad1704ee");

        try {

            String POST_PARAMS = "vads_action_mode=" + obj.getVads_action_mode() + "&vads_amount=" + obj.getVads_amount() + "&vads_ctx_mode=" + obj.getVads_ctx_mode()
                    + "&vads_currency=" + obj.getVads_currency() + "&vads_cust_cell_phone=" + obj.getVads_cust_cell_phone()
                    + "&vads_cust_email=" + obj.getVads_cust_email() + "&vads_cust_first_name=" + obj.getVads_cust_first_name()
                    + "&vads_cust_last_name=" + obj.getVads_cust_last_name() + "&vads_cust_phone=" + obj.getVads_cust_phone()
                    + "&vads_page_action=" + obj.getVads_page_action() + "&vads_payment_config=" + obj.getVads_payment_config()
                    + "&vads_site_id=" + obj.getVads_site_id() + "&vads_trans_date=" + obj.getVads_trans_date()
                    + "&vads_trans_id=" + obj.getVads_trans_id() + "&vads_ext_info_uno=" + obj.getVads_ext_info_uno()
                    + "&vads_ext_info_dos=" + obj.getVads_ext_info_dos() + "&vads_ext_info_tres=" + obj.getVads_ext_info_tres()
                    + "&vads_ext_info_cuatro=" + obj.getVads_ext_info_cuatro() + "&vads_version=" + obj.getVads_version()
                    + "&signature=" + obj.getSignature();
            System.out.println("parametros envio payzend " + POST_PARAMS);

            url = urlString + "?=" + POST_PARAMS;

        } catch (Exception e) {

            e.printStackTrace();

        }
        return url;
        //

    }

    //Recibir pago de tn pagos todas las pasarelas
    public void RecargarPasarela(Long idbenefactor, String tdoc, String docben, String telrec, String valor, String ciudad, String ip, String comision) {

        System.out.println("recarga inpec " + idbenefactor + " " + tdoc + " " + docben + " " + telrec + " " + valor + " " + ciudad + " " + ip + " " + comision);

        StringBuilder err = new StringBuilder();
        //Consultando PPL
        // TelefoniaManager benef = beneficiarioFacade.TeleManagerbyIdBene(new BigInteger(docben), tdoc);
        TelefoniaJson benef = consultarPpl(tdoc, docben, err);
        //TODO: validar beneficiario
//        if (!validarTelefoniaManager(benef, err)) {
//            return;
//        }
        //TODO: Validar si es por TNPagos que halla saldo suficiente

        String nombenef = benef.getLastname();

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            //1. Registrar beneficiarop
            Beneficiario beneficiario = registrarBeneficiario(docben, benef, idbenefactor, nombenef, tdoc, sess);
            beneficiario.getIdbeneficiario();
            //2. Registrar recaudd
            Benefactor benefactor = benefactorFacade.findByNumID(idbenefactor);
            Recaudo recaudo = registrarRecaudo(idbenefactor, beneficiario.getIdbeneficiario(), valor, benef, ip, telrec, sess);

            //TODO: 4. Si el medio de pago es TNpagos (SubDistribuidor) : Registrar movimiento de salida, Syncronizar la cuenta
            Cuenta cuenta = cuentaFacade.findByCuentaId(idbenefactor);
            if (cuenta != null) {

                registrarMovientoSalidaBen(cuenta, recaudo, valor, sess);

                syncCuenta(idbenefactor, cuenta, recaudo, valor, sess, err);
            }

            //TODO . Enviar SMS
            // enviarSms(err);
            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

    }

    public String RecargarWebTNPagos(
            String Reference1,
            String Reference2,
            String Reference3,
            String Amount,
            String Description,
            String MerchantOption2,
            String City,
            String IdType,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje
    ) {

        String city = City.toUpperCase();
        String error_mensaje = " ";
        String alert = "";
        StringBuilder err = new StringBuilder();
        String nombenef = "";
        String docben = "";
        String idbenef = "";

        String men = mensaje.replaceAll("[^\\p{ASCII}]", "");

        Ciudad ciud = ciudadFacade.consultarPPLCIUDAD(city, err);

        int Test = Integer.parseInt(Amount);

        if (Test < 20000) {
            error_mensaje = "El monto de la recarga debe ser minimo de $ 20000 ";
        } else {
            if (ciud == null) {
                error_mensaje = "La Ciudad Digitada asociada a la persona privada de la libertad"
                        + " no existe en nuestros registros,"
                        + "Por favor comuniquese con el Administrador Del Sistema De Recargas";

            } else {
                TelefoniaJson benef = consultarPPLDOC(Reference2, err);

                if (benef == null) {
                    error_mensaje = "El registro correspondiente al número de identificación ingresado no se encuentra ,Por favor verifique y vuelva a intentarlo";

                } else {

                    System.out.println("codigo y mensaje de  error " + codigo + "" + mensaje);

                    nombenef = benef.getLastname();
                    docben = benef.getCedula();
                    idbenef = benef.getId();
                    //2. Registrar beneficiaro
                    Benefactor benefactor = benefactorFacade.findByNumDocumento(Reference3);

                    Beneficiario rbeneficiario = registrarBeneficiariopasarela(docben, benef, benefactor.getIdbenefactor(), nombenef, tdoc);

                    rbeneficiario.getIdbeneficiario();

                    //3. Registrar recaudo
                    Integer idbeneficiarios = (int) (long) rbeneficiario.getIdbeneficiario();
                    Beneficiario beneficiario = beneficiarioFacade.findByNumIDBen(idbeneficiarios);

                    Recaudo r = ConsultarRecaudo(Reference1, Amount);

                    String estrecaudo = r.getEstado();

                    Double valorcomision = r.getValorcomision();

                    double vneto = Double.parseDouble(Amount);

                    Double valorrec = vneto - valorcomision;
                    String recarga = "" + valorrec;

                    // estado recaudo valido
                    if (estrecaudo != "VALIDO") {

                        //TODO: 3. Registrar los detalles del pago
                        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class
                        );

                        Recaudo c = Pasareladeldia(Reference1);

                        //  ParametrosRecaudo p = SincronizarRecaudoPayzend(benefactor, recarga, benef, codigotransaccion, Reference3);
                        Transacciones pt = transaccionesFacade.findByrecaudoId(Reference1);

                        if (pt == null) {

                            transaccionesFacade.transaccionrecaudo(
                                    Reference1,
                                    "00",
                                    codigotransaccion,
                                    formaPago,
                                    franquicia,
                                    descripcion,
                                    Referencia1,
                                    fechaPago,
                                    reciboPago,
                                    codigo,
                                    men
                            );

                            // String codrec = p.getId();
                            RecaudoActualisar(Reference1, "00", Referencia1);

                            transaccionesFacade.SmsTeleAmigo(
                                    Reference1,
                                    Reference2,
                                    Reference3,
                                    IdType,
                                    MerchantOption2,
                                    Amount);

                            error_mensaje = "Alerta:  Transaccion Terminada, Codigo 000 Exitosa ";

                        }
                    } else {
                        error_mensaje = "Alerta:  Transaccion Terminada, Codigo 000 Exitosa y la transaccion ya existia";
                    }

                }
            }

        }
        return error_mensaje;

    }

    public String DetallesRecargaTNPagos(Benefactor benefactor,
            Beneficiario beneficiario,
            Recaudo recaudo,
            String pin,
            String td,
            String telefonosms,
            String valor,
            String codigotransaccion,
            String formaPago,
            String franquicia,
            String descripcion,
            String Referencia1,
            String fechaPago,
            String reciboPago,
            String codigo,
            String mensaje
    ) {
        String idbenef = "";
        StringBuilder err = new StringBuilder();

        String error_mensaje = "";
        //  Recaudo r = consultarecaudo(idrecaudo);
        TelefoniaJson benefi = consultarPpl(td, pin, err);
        idbenef = benefi.getId();
        PasarelasPagosConfig pasarela = paramFacade.getParamFromCache(PasarelasPagosConfig.class);

        Recaudo c = Pasareladeldiad(recaudo.getIdrecaudo());

        String idbenefactor = "" + benefactor.getIdbenefactor();
        String idrecaudo = "" + recaudo.getIdrecaudo();
        ParametrosRecaudo p = procesarrecaudoserv(idbenefactor, valor, benefi, codigotransaccion, idrecaudo);

        Transacciones t = transaccionesFacade.findByrecaudoId(idrecaudo);
        if (t == null) {

            transaccionesFacade.creartransaccion(
                    idrecaudo,
                    p.getId(),
                    codigotransaccion,
                    formaPago,
                    franquicia,
                    descripcion,
                    Referencia1,
                    fechaPago,
                    reciboPago,
                    codigo,
                    mensaje
            );

            String codrec = p.getId();

            actualisarrecaudo(idrecaudo, codrec, Referencia1);

            transaccionesFacade.emviosms(idbenefactor,
                    p.getId(),
                    idrecaudo,
                    pin,
                    td,
                    telefonosms,
                    valor);
            error_mensaje = "Transaccion Terminada";

        } else {
            error_mensaje = "Hubo un error por favor verifique y vuelva a intenterlo";
        }

        return error_mensaje;
    }

    private ParametrosRecaudo SincronizarRecaudoPayzend(Benefactor benefactor, String valor, TelefoniaJson benef, String codigotransaccion, String Reference3) {
        System.out.println("PARAMETROS RECARGA " + benefactor.getIdbenefactor() + valor + benef.getCedula() + codigotransaccion + Reference3);
        TelefoniaConfig tc = paramFacade.getParamFromCache(TelefoniaConfig.class
        );
        String url2 = tc.getProtocolo().toLowerCase() + "://" + tc.getHost() + "/restwebtn/recargatn.php";

        Benefactor lst = benefactorFacade.findByNumID(new Long(idbenefactor));
        Recaudo m = consultarecaudo(Reference3);
        //3. Recargar
        ParametrosRecaudo pr = new ParametrosRecaudo();

        pr.setFuente(lst.getIdpersona().getNombres() + " " + lst.getIdpersona().getApellidos());//persona o identificación de quien esta haciendo la recarga.
        pr.setIp(m.getLog());//ip del servidor de aplicación, donde esta su servidor
        pr.setDestino(benef.getCedula());// Es el id del pin del interno.
        pr.setEpc(benef.getTariffgroupname()); //establecimiento donde esta el interno. 
        pr.setMonto(new Double(valor));//Es el valor a recargar en el pin del interno.
        pr.setOrigen(new Long(codigotransaccion));// Es la factura, el recibo o id que envía su aplicación.

        return recargar(url2, pr);

    }

    public void RecaudoActualisar(String idrecaudo, String codrec, String Referencia1) {
        StringBuilder error = new StringBuilder();
        beginTransaction();
        SessionImpl sess = getSess();

        try {

            String sql = " Update  recaudo "
                    + "SET cod_pago = '" + codrec + "' ,"
                    + "establecimiento = '" + Referencia1 + "' ,"
                    + "estado = 'VALIDO' "
                    + "  WHERE idrecaudo = " + idrecaudo;
            System.out.println("act recaudo" + sql);
            sess.createSQLQuery(sql).executeUpdate();

        } catch (Exception e) {
            error.append("FALLA: actualisando recaudos: ").append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }

        endTransaction();

    }

    public long countTotalRecaudosFechas(String desde, String hasta, String idbenefactor, String idpasarela) {
        String nombres = "";
        String apellidos = "";

        if (idbenefactor.equals("")) {
            nombres = "";
            apellidos = "";
        } else {

            String[] parts = idbenefactor.split(" ");
            nombres = parts[0]; // 123
            apellidos = parts[1]; // 654321
        }

        String sql = "SELECT "
                + " COUNT(*)"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where "
                + " recaudo.created_at >= to_timestamp('" + desde + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.created_at <= to_timestamp('" + hasta + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and cast(recaudo.pasareladia as  text)  lIKE '%" + idpasarela + "%' "
                + " and cast(persona.nombres as  text)  lIKE '%" + nombres + "%'"
                + " and cast(persona.apellidos as  text)  lIKE '%" + apellidos + "%'";

        System.out.println("conteo recaudos :" + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();

    }

    public long countTotalRecaudosFechasWebServices(String desde, String hasta) {

        String sql = "SELECT "
                + " COUNT(*)"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where "
                + " recaudo.created_at >= to_timestamp('" + desde + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.created_at <= to_timestamp('" + hasta + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.idpasarela <> 1 ";

        System.out.println("conteo recaudos :" + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();

    }

    public List<Recaudo> listrecaudosById(String desde, String hasta, String idbenefactor, String idpasarela) {
        String nombres = "";
        String apellidos = "";

        if (idbenefactor.equals("")) {
            nombres = "";
            apellidos = "";
        } else {

            String[] parts = idbenefactor.split(" ");
            nombres = parts[0]; // 123
            apellidos = parts[1]; // 654321
        }

        String sql = "SELECT "
                + " COUNT(recaudo.idrecaudo) as Codigo_Recaudo,recaudo.estado"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where "
                + " recaudo.created_at >= to_timestamp('" + desde + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.created_at <= to_timestamp('" + hasta + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and cast(recaudo.pasareladia as  text)  lIKE '%" + idpasarela + "%' "
                + " and cast(persona.nombres as  text)  lIKE '%" + nombres + "%'"
                + " and cast(persona.apellidos as  text)  lIKE '%" + apellidos + "%'"
                + " and recaudo.idpasarela = 1"
                + " group by recaudo.estado";

        System.out.println("conteo recaudos :" + sql);

        List<Recaudo> lstR = new ArrayList<>();

        if (!findNativeGeneric(sql).isEmpty()) {
            List<Object[]> lst = findNativeGeneric(sql);
            for (Object[] o : lst) {
                Recaudo e = new Recaudo();
                e.setIdrecaudo(new Long(o[0].toString()));
                e.setEstado(o[1].toString());

                lstR.add(e);

            }

        } else {

            lstR = new ArrayList<>();

        }

        return lstR;

    }

    public List<PieRecaudos> listrecaudosBy(String desde, String hasta, String idbenefactor, String idpasarela) {
        String nombres = "";
        String apellidos = "";

        if (idbenefactor.equals("")) {
            nombres = "";
            apellidos = "";
        } else {

            String[] parts = idbenefactor.split(" ");
            nombres = parts[0]; // 123
            apellidos = parts[1]; // 654321
        }

        String sql = "SELECT "
                + " COUNT(recaudo.idrecaudo) as Codigo_Recaudo,recaudo.estado"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where "
                + " recaudo.created_at >= to_timestamp('" + desde + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.created_at <= to_timestamp('" + hasta + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and cast(recaudo.pasareladia as  text)  lIKE '%" + idpasarela + "%' "
                + " and cast(persona.nombres as  text)  lIKE '%" + nombres + "%'"
                + " and cast(persona.apellidos as  text)  lIKE '%" + apellidos + "%'"
                + " and recaudo.idpasarela = 1 "
                + " group by recaudo.estado";

        System.out.println("conteo recaudos :" + sql);

        List<PieRecaudos> lstR = new ArrayList<>();

        if (!findNativeGeneric(sql).isEmpty()) {
            List<Object[]> lst = findNativeGeneric(sql);
            for (Object[] o : lst) {
                PieRecaudos e = new PieRecaudos();
                e.setRecaudos(new Integer(o[0].toString()));
                e.setEstado(o[1].toString());

                lstR.add(e);

            }

        } else {

            lstR = new ArrayList<>();

        }

        return lstR;

    }

    public List<PieRecaudos> listrecaudosByWS(String desde, String hasta) {

        String sql = "SELECT "
                + " COUNT(recaudo.idrecaudo) as Codigo_Recaudo,recaudo.estado"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where "
                + " recaudo.created_at >= to_timestamp('" + desde + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.created_at <= to_timestamp('" + hasta + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.idpasarela <> 1"
                + " group by recaudo.estado";

        System.out.println("conteo recaudos :" + sql);

        List<PieRecaudos> lstR = new ArrayList<>();

        if (!findNativeGeneric(sql).isEmpty()) {
            List<Object[]> lst = findNativeGeneric(sql);
            for (Object[] o : lst) {
                PieRecaudos e = new PieRecaudos();
                e.setRecaudos(new Integer(o[0].toString()));
                e.setEstado(o[1].toString());

                lstR.add(e);

            }

        } else {

            lstR = new ArrayList<>();

        }

        return lstR;

    }

    public List<PieRecaudos> listRecaudosCompleta(String desde, String hasta) {
        String nombres = "";
        String apellidos = "";

        String sql = "SELECT "
                + " COUNT(recaudo.idrecaudo) as Codigo_Recaudo,recaudo.estado"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where "
                + " recaudo.created_at >= to_timestamp('" + desde + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.created_at <= to_timestamp('" + hasta + "', 'yyyy-mm-dd hh24:mi:ss')"
                + " and recaudo.idpasarela =  1 "
                + " group by recaudo.estado";

        System.out.println("conteo recaudos :" + sql);

        List<PieRecaudos> lstR = new ArrayList<>();

        if (!findNativeGeneric(sql).isEmpty()) {
            List<Object[]> lst = findNativeGeneric(sql);
            for (Object[] o : lst) {
                PieRecaudos e = new PieRecaudos();
                e.setRecaudos(new Integer(o[0].toString()));
                e.setEstado(o[1].toString());

                lstR.add(e);

            }

        } else {

            lstR = new ArrayList<>();

        }

        return lstR;

    }

    public List<PieRecaudos> listRecaudosCompletaWS() {
        String nombres = "";
        String apellidos = "";

        String sql = "SELECT "
                + " COUNT(recaudo.idrecaudo) as Codigo_Recaudo,recaudo.estado"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor"
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " where  recaudo.idpasarela <> 1 "
                + " group by recaudo.estado";

        System.out.println("conteo recaudos :" + sql);

        List<PieRecaudos> lstR = new ArrayList<>();

        if (!findNativeGeneric(sql).isEmpty()) {
            List<Object[]> lst = findNativeGeneric(sql);
            for (Object[] o : lst) {
                PieRecaudos e = new PieRecaudos();
                e.setRecaudos(new Integer(o[0].toString()));
                e.setEstado(o[1].toString());

                lstR.add(e);

            }

        } else {

            lstR = new ArrayList<>();

        }

        return lstR;

    }

    public void ActualizaPromoRecaudo(String ref1, double vpromo, Integer idpromo, String ValorPromocion) {

        StringBuilder error = new StringBuilder();
        beginTransaction();
        SessionImpl sess = getSess();

        try {

            String sql = " Update  recaudo "
                    + " SET valorpromocion = " + vpromo + ","
                    + " promo = " + ValorPromocion + ""
                    + "  WHERE idrecaudo = " + ref1;
            System.out.println("act recaudo PROMOCION" + sql);
            sess.createSQLQuery(sql).executeUpdate();

            String sqld = " insert into recaudopromo (idpromocion,idrecaudo)  values "
                    + "( '" + idpromo + "','" + ref1 + "' )";
            System.out.println("act recaudo PROMOCION" + sqld);
            sess.createSQLQuery(sqld).executeUpdate();

        } catch (Exception e) {
            error.append("FALLA: actualisando recaudo: ").append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }

        endTransaction();

    }

    public long conteoRecaudos(Benefactor b) {
        String sql = "SELECT COUNT(recaudo.idrecaudo)"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + " WHERE   recaudo.created_at > current_date - interval '1' MONTH and  benefactor.idbenefactor = '" + b.getIdbenefactor() + "'";

        System.out.println("el conteo de los recaudos es " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public Double SumaRecaudos(Benefactor b) {
        String sql = "SELECT SUM(recaudo.valor)"
                + " FROM recaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor "
                + " join persona on benefactor.idpersona = persona.idpersona "
                + " WHERE   recaudo.created_at > current_date - interval '1' MONTH "
                + " and   recaudo.estado = 'VALIDO' "
                + " and  benefactor.idbenefactor = '" + b.getIdbenefactor() + "'";

        System.out.println("el conteo de los recaudos es " + sql);
        return numFromSQL(sql, new Double("0"));
    }

}
