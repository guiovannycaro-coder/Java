/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.facade.entity;

import com.tncity.config.ParamFacade;
import com.tncity.config.pojoaux.ParametrosSmSText;
import com.tncity.config.pojoaux.ParametrosSmsConfig;
import com.tncity.config.pojoaux.ParametrosSmsTeleamigoConfig;
import com.tncity.config.pojoaux.ParametrosTeleamigo;
import com.tncity.facade.general.AbstractFacade;
import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Ciudad;
import com.tncity.jpa.pojo.Indicativospaises;
import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Transacciones;
import com.tncity.jpa.pojo.Transmensajetexto;
import com.tncity.jpa.pojoaux.ParametrosSmsRespuesta;
import com.tncity.jpa.pojoaux.TelefoniaJson;
import com.tncity.util.JSONObject;
import com.tncity.util.JsonUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.Path;
import javax.ws.rs.core.MediaType;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.hibernate.impl.SessionImpl;

import org.json.*;

@Stateless
public class TransaccionesFacade extends AbstractFacade<Transacciones> {

    @EJB
    ParamFacade paramFacade;

    @EJB
    BeneficiarioFacade beneficiarioFacade;

    @EJB
    TransaccionesSmSFacade smstextFacade;

    @EJB
    BenefactorFacade benefactorFacade;

    @EJB
    CiudadFacade ciudadesFacade;

    @EJB
    IndicativosFacade indicativoFacade;

    @EJB
    RecaudoFacade recaudoFacade;

    @PersistenceUnit
    private EntityManagerFactory emf;

    @Override
    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public TransaccionesFacade() {
        super(Transacciones.class);
    }

    @Override
    protected String[] attrsQueryLight() {
        String[] attrs = {"idtransaccion", "codtransaccion", "formapago", "franquicia", "descripćion", "referencia1",
            "fechapago", "numerorecibo", "codigo", "mensajeerror", "idrecaudo", "codigoint"
        };
        return attrs;
    }

    @Override
    protected String[] attrFullTextCriteria() {
        String[] attrs = {"idtransaccion", "codtransaccion", "formapago", "franquicia", "descripćion", "referencia1",
            "fechapago", "numerorecibo", "codigo", "mensajeerror", "idrecaudo", "codigoint"
        };
        return attrs;
    }

    @Override
    protected Transacciones parseObject(Object[] o) {
        Transacciones p = new Transacciones((Long) o[0]);
        p.setCodtransaccion(o[1].toString());
        p.setFormapago(o[2].toString());
        p.setFranquicia(o[3].toString());
        p.setDescripcion(o[4].toString());
        p.setReferencia1(o[5].toString());
        p.setFechapago(o[6].toString());
        p.setNumerorecibo(o[7].toString());
        p.setCodigo(new BigInteger(o[8].toString()));
        p.setMensajeerror(o[9].toString());

        p.setCodigoint(o[10].toString());

        return p;
    }

    @Override
    public void create(Transacciones obj, StringBuilder err) {
        createGeneral(obj, err);
    }

    @Override
    public void edit(Transacciones obj, StringBuilder err) {
        editGeneral(obj, err);
    }

    @Override
    public void delete(Object idpais, StringBuilder err) {
        deleteGeneral(idpais, err);
    }

    public Transacciones findByIdTransaccion(String id) {
        String hql = "SELECT * FROM transacciones WHERE idtransaccion='" + id + "'";
        return objectFromHQL(hql);
    }

    public void creartransaccion(
            String idrecaudo,
            String log,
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
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = "Insert into  transacciones ("
                    + "codtransaccion,"
                    + "formapago,"
                    + "franquicia,"
                    + "descripcion,"
                    + "referencia1,"
                    + "fechapago,"
                    + "numerorecibo,"
                    + "codigo,"
                    + "mensajeerror,"
                    + "idrecaudo,"
                    + "codigoint"
                    + ") values ("
                    + "'" + codigotransaccion + "',"
                    + "'" + formaPago + "',"
                    + "'" + franquicia + "',"
                    + "'" + descripcion + "',"
                    + "'" + Referencia1 + "',"
                    + "'" + fechaPago + "',"
                    + "'" + reciboPago + "',"
                    + "'" + codigo + "',"
                    + "'" + mensaje + "',"
                    + "'" + idrecaudo + "',"
                    + "'" + log + "' )";

            System.out.println("insert  transaccion: " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public void transaccionrecaudo(
            String Reference1,
            String log,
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
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = "Insert into  transacciones ("
                    + "codtransaccion,"
                    + "formapago,"
                    + "franquicia,"
                    + "descripcion,"
                    + "referencia1,"
                    + "fechapago,"
                    + "numerorecibo,"
                    + "codigo,"
                    + "mensajeerror,"
                    + "idrecaudo,"
                    + "codigoint"
                    + ") values ("
                    + "'" + codigotransaccion + "',"
                    + "'" + formaPago + "',"
                    + "'" + franquicia + "',"
                    + "'" + descripcion + "',"
                    + "'" + Referencia1 + "',"
                    + "'" + fechaPago + "',"
                    + "'" + reciboPago + "',"
                    + "'" + codigo + "',"
                    + "'" + mensaje + "',"
                    + "'" + Reference1 + "',"
                    + "'" + log + "' )";

            System.out.println("insert  transaccion: " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public void CrearOtraTransaccion(
            Recaudo recaudo,
            String log,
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
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = "Insert into  transacciones ("
                    + "codtransaccion,"
                    + "formapago,"
                    + "franquicia,"
                    + "descripcion,"
                    + "referencia1,"
                    + "fechapago,"
                    + "numerorecibo,"
                    + "codigo,"
                    + "mensajeerror,"
                    + "idrecaudo,"
                    + "codigoint"
                    + ") values ("
                    + "'" + codigotransaccion + "',"
                    + "'" + formaPago + "',"
                    + "'" + franquicia + "',"
                    + "'" + descripcion + "',"
                    + "'" + Referencia1 + "',"
                    + "'" + fechaPago + "',"
                    + "'" + reciboPago + "',"
                    + "'" + codigo + "',"
                    + "'" + mensaje + "',"
                    + "'" + recaudo.getIdrecaudo() + "',"
                    + "'" + log + "' )";

            System.out.println("insert  transaccion: " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public Transacciones findByrecaudoId(String idrecaudo) {

        String hql = "SELECT b "
                + "  FROM Transacciones b "
                + " WHERE b.idrecaudo ='" + idrecaudo + "'";
        System.out.println("busq idrecaudo " + hql);

        return objectFromHQL(hql);
    }

    public Transacciones findByOtroRecaudoId(Recaudo recaudo) {

        String hql = "SELECT b "
                + "  FROM Transacciones b "
                + " WHERE b.idrecaudo ='" + recaudo.getIdrecaudo() + "'";
        System.out.println("busq idrecaudo" + hql);
        return objectFromHQL(hql);
    }

    public ParametrosSmsRespuesta emviosms(String idbenefactor,
            String idbeneficiario,
            String idrecaudo,
            String pin,
            String td,
            String telefonosms,
            String valor) {

        System.out.println("url sms " + idbenefactor
                + idbeneficiario
                + idrecaudo
                + pin
                + td
                + telefonosms
                + valor);

        try {
            //  String post = "{\"codigo\":\"123458\",\"numero\":\"5713157371236\",\"mensaje\":\"Prueba\",\"flash\":\"normal\",\"token\":\"3dG5jb2-mxvbWJpYSBlbXByZ-pXNhIGNvbiBj-2b24gbml0IDE5-wMC4yNTIuMT-3A3LjUyb\"}";

            String cod = CrearCodigoSeguridad(idbenefactor,
                    idbeneficiario,
                    idrecaudo,
                    pin,
                    td,
                    telefonosms,
                    valor);
            String codarea;
            System.out.println("idben" + pin);
            Beneficiario ben = beneficiarioFacade.findByNumPin(pin);

            ParametrosSmSText resu = paramFacade.getParamFromCache(ParametrosSmSText.class);

            ParametrosSmsConfig parsms = paramFacade.getParamFromCache(ParametrosSmsConfig.class);

            String mensajetxt = resu.getMensaje() + ben.getNombresApellidos() + " El valor de $ " + valor;

            String text = mensajetxt.replace(" ", "_");
            Recaudo r = recaudoFacade.Pasareladeldia(idrecaudo);
            String ciudad = r.getCiudad();
            Ciudad city = ciudadesFacade.findIDCiudad(ciudad);

            String iddepartamento = "" + city.getIddepartamento().getIddepartamento();

            Indicativospaises i = indicativoFacade.Indicativociudad(iddepartamento);

            if (i == null) {
                codarea = "57";
            } else {
                codarea = "" + i.getCodarea();
            }

            String datos = "codigo=" + cod + "&numero=" + codarea + telefonosms + "&mensaje=" + text + "&flash=" + resu.getFlash() + "&token=" + resu.getToken_empresa() + "";

            String url = parsms.getProtocolo().toLowerCase() + "://" + parsms.getHost() + "?";

            System.out.println("datos sms " + datos);
            System.out.println("url sms " + url);

            URL myUrl = new URL(url + datos);
            System.out.println("url sms " + myUrl);
            URLConnection conn = myUrl.openConnection();
            conn.setDoOutput(true);
            // Get the response
            BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            while ((line = rd.readLine()) != null) {
                // Print the response output...

                System.out.println(line);

                ParametrosSmsRespuesta res = JsonUtil.jsonToObject(line, ParametrosSmsRespuesta.class);

                crearlogSmStext(idrecaudo, res);

                return res;

            }
            rd.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }

    public String smstext(String Reference1,
            String Reference2,
            String Reference3,
            String IdType,
            String MerchantOption2,
            String Amount) {

        String lt = "";
        System.out.println("url sms " + Reference1
                + Reference2
                + Reference3
                + IdType
                + MerchantOption2
                + Amount
        );

        try {
            String cod = CCodigoSeguridadTNPagos(Reference1,
                    Reference2,
                    Reference3,
                    IdType,
                    MerchantOption2,
                    Amount);

            String codarea;
            System.out.println("idben" + Reference2);
            Beneficiario ben = beneficiarioFacade.findByNumPin(Reference2);

            ParametrosSmSText resu = paramFacade.getParamFromCache(ParametrosSmSText.class);

            ParametrosSmsConfig parsms = paramFacade.getParamFromCache(ParametrosSmsConfig.class);

            String mensajetxt = resu.getMensaje() + ben.getNombresApellidos() + " El valor de $ ";

            String text = mensajetxt;
            Recaudo r = recaudoFacade.Pasareladeldia(Reference3);
            String ciudad = r.getCiudad().toUpperCase();
            Ciudad city = ciudadesFacade.findIDCiudad(ciudad.toUpperCase());

            String iddepartamento = "" + city.getIddepartamento().getIddepartamento();

            Indicativospaises i = indicativoFacade.Indicativociudad(iddepartamento);

            if (i == null) {
                codarea = "57";
            } else {
                codarea = "" + i.getCodarea();
            }

            String datos = "codigo=" + cod + "&numero=" + codarea + MerchantOption2 + "&mensaje=" + text + "&flash=" + resu.getFlash() + "&token=" + resu.getToken_empresa() + "";

            String url = parsms.getProtocolo().toLowerCase() + "://" + parsms.getHost() + "?";

            System.out.println("datos sms " + datos);
            System.out.println("url sms " + url);

            URL myUrl = new URL(url + datos);
            System.out.println("url sms " + myUrl);
            URLConnection conn = myUrl.openConnection();
            conn.setDoOutput(true);
            // Get the response
            BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            while ((line = rd.readLine()) != null) {
                // Print the response output...

                // TnPagoslogSmStext(Reference3, res);
            }
            smsteleamigos(Reference1,
                    Reference2,
                    Reference3,
                    IdType,
                    MerchantOption2,
                    r.getValor());

        } catch (Exception e) {
            e.printStackTrace();
        }
        return lt;

    }

    public String smsteleamigos(String Reference1,
            String Reference2,
            String Reference3,
            String IdType,
            String MerchantOption2,
            double Amount) {
        try {
            //  String post = "{\"codigo\":\"123458\",\"numero\":\"5713157371236\",\"mensaje\":\"Prueba\",\"flash\":\"normal\",\"token\":\"3dG5jb2-mxvbWJpYSBlbXByZ-pXNhIGNvbiBj-2b24gbml0IDE5-wMC4yNTIuMT-3A3LjUyb\"}";

            String codarea;
            System.out.println("idben" + Reference2);
            Beneficiario ben = beneficiarioFacade.findByNumPin(Reference2);

            ParametrosSmSText resu = paramFacade.getParamFromCache(ParametrosSmSText.class);

            ParametrosSmsTeleamigoConfig parsms = paramFacade.getParamFromCache(ParametrosSmsTeleamigoConfig.class);

            String mensajetxt = resu.getMensaje() + ben.getNombresApellidos() + " El valor de $ " + Amount;

            String text = mensajetxt.replace(" ", "%20");
            //String text = mensajetxt;
            Recaudo r = recaudoFacade.Pasareladeldia(Reference1);
            String ciudad = r.getCiudad().toUpperCase();
            System.out.println("ciudad " + ciudad);
            Ciudad city = ciudadesFacade.findIDCiudad(ciudad.toUpperCase());

            String iddepartamento = "" + city.getIddepartamento().getIddepartamento();

            Indicativospaises i = indicativoFacade.Indicativociudad(iddepartamento);

            if (i == null) {
                codarea = "57";
            } else {
                codarea = "" + i.getCodarea();
            }

            String gsm = codarea + MerchantOption2;

            String POST_PARAMS = "user=" + parsms.getUser() + "&password=" + parsms.getPassword() + "&sender=" + parsms.getSender() + "&SMSText=" + text + "&GSM=" + gsm + "&type=" + parsms.getType() + "";
            String url = parsms.getProtocolo().toLowerCase() + "://" + parsms.getHost();

            System.out.println("datos sms " + gsm);
            System.out.println("url sms " + url);

            int connectTimeout = 1000;
            HttpURLConnection postConnection = null;

            URL objurl = new URL(url);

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
                String xml = response.toString();

                TnPagoslogSmStext(xml, Reference1);

            } else {
                System.out.println("POST NOT WORKED");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }

    public String SmsTeleAmigo(String Reference1,
            String Reference2,
            String Reference3,
            String IdType,
            String MerchantOption2,
            String Amount) {
        try {
            //  String post = "{\"codigo\":\"123458\",\"numero\":\"5713157371236\",\"mensaje\":\"Prueba\",\"flash\":\"normal\",\"token\":\"3dG5jb2-mxvbWJpYSBlbXByZ-pXNhIGNvbiBj-2b24gbml0IDE5-wMC4yNTIuMT-3A3LjUyb\"}";

            String codarea;
            System.out.println("idben" + Reference2);
            Beneficiario ben = beneficiarioFacade.findByNumPin(Reference2);

            ParametrosSmSText resu = paramFacade.getParamFromCache(ParametrosSmSText.class);

            ParametrosSmsTeleamigoConfig parsms = paramFacade.getParamFromCache(ParametrosSmsTeleamigoConfig.class);

            String mensajetxt = resu.getMensaje() + ben.getNombresApellidos() + " El valor de $ " + Amount;

            String text = mensajetxt.replace(" ", "%20");
            //String text = mensajetxt;
            Recaudo r = recaudoFacade.Pasareladeldia(Reference1);
            String ciudad = r.getCiudad().toUpperCase();
            System.out.println("ciudad " + ciudad);
            Ciudad city = ciudadesFacade.findIDCiudad(ciudad.toUpperCase());

            String iddepartamento = "" + city.getIddepartamento().getIddepartamento();

            Indicativospaises i = indicativoFacade.Indicativociudad(iddepartamento);

            if (i == null) {
                codarea = "57";
            } else {
                codarea = "" + i.getCodarea();
            }

            String gsm = codarea + MerchantOption2;

            String POST_PARAMS = "user=" + parsms.getUser() + "&password=" + parsms.getPassword() + "&sender=" + parsms.getSender() + "&SMSText=" + text + "&GSM=" + gsm + "&type=" + parsms.getType() + "";
            String url = parsms.getProtocolo().toLowerCase() + "://" + parsms.getHost();

            System.out.println("datos sms " + gsm);
            System.out.println("url sms " + url);

            int connectTimeout = 1000;
            HttpURLConnection postConnection = null;

            URL objurl = new URL(url);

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
                String xml = response.toString();

                TnPagoslogSmStext(xml, Reference1);

            } else {
                System.out.println("POST NOT WORKED");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }

    private String CrearCodigoSeguridad(String idbenefactor,
            String idbeneficiario,
            String idrecaudo,
            String pin,
            String td,
            String telefonosms,
            String valor) {

        String msm = "";
        try {

            String password = idbenefactor + idbeneficiario + idrecaudo + pin + td + telefonosms + valor;

            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashInBytes = md.digest(password.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashInBytes) {
                sb.append(String.format("%02x", b));
            }

            msm = sb.toString();
        } catch (Exception e) {

        }
        return msm;

    }

    private void crearlogSmStext(String idrecaudo, ParametrosSmsRespuesta res) {
        System.out.println("id  recaudo mensajes" + idrecaudo);
        Transacciones t = findByrecaudoId(idrecaudo);

        String trans = "" + t.getIdtransaccion();
        System.out.println("cant mensajes" + res.getCantidad_mensajes());
        System.out.println("idtransaccion" + trans);
        smstextFacade.crearsmstext(trans, res);
    }

    public void TnPagoslogSmStext(String line, String Reference1) {
        System.out.println("id  recaudo mensajes" + Reference1);
        Transacciones t = findByrecaudoId(Reference1);

        String trans = "" + t.getIdtransaccion();
        System.out.println("datos mensaje " + line);

        smstextFacade.crearsmstexttnpagos(line, t, Reference1);
    }

    public List<Transacciones> Todastransacciones(String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "transacciones.idtransaccion,"
                + "transacciones.codtransaccion ,"
                + "transacciones.formapago ,"
                + "transacciones.franquicia,"
                + "transacciones.descripcion ,"
                + "transacciones.referencia1 ,"
                + "transacciones.fechapago,"
                + "transacciones.numerorecibo ,"
                + "transacciones.codigo ,"
                + "transacciones.mensajeerror,"
                + "transacciones.codigoint,"
                + "transacciones.idrecaudo"
                + " from transacciones  "
                + " join transmensajetexto on transmensajetexto.transaccionid = transacciones.idtransaccion\n"
                + " ORDER BY transacciones." + attrOrder + " " + ascDesc;
        System.out.println("toda pasarela: " + sql);

        List<Transacciones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Transacciones t = new Transacciones(new Long(o[0].toString()));

            t.setCodtransaccion(o[1].toString());
            t.setFormapago(o[2].toString());
            t.setFranquicia(o[3].toString());
            t.setDescripcion(o[4].toString());
            t.setReferencia1(o[5].toString());
            t.setFechapago(o[6].toString());
            t.setNumerorecibo(o[7].toString());
            t.setCodigo(new BigInteger(o[8].toString()));
            t.setMensajeerror(o[9].toString());
            t.setCodigoint(o[10].toString());
            t.setIdrecaudo(new Recaudo(new Long(o[11].toString())));

            lstR.add(t);

        }
        return lstR;
    }

    public List<Transacciones> transaccionById(Integer idtransaccion, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "transacciones.idtransaccion,"
                + "transacciones.codtransaccion ,"
                + "transacciones.formapago ,"
                + "transacciones.franquicia,"
                + "transacciones.descripcion ,"
                + "transacciones.referencia1 ,"
                + "transacciones.fechapago,"
                + "transacciones.numerorecibo ,"
                + "transacciones.codigo ,"
                + "transacciones.mensajeerror,"
                + "transacciones.codigoint,"
                + "transacciones.idrecaudo"
                + " from transacciones  "
                + " where transacciones.idtransaccion = '" + idtransaccion + "'\n"
                + " ORDER BY transacciones." + attrOrder + " " + ascDesc;
        System.out.println("historia recaudo: " + sql);

        List<Transacciones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Transacciones t = new Transacciones(new Long(o[0].toString()));

            t.setCodtransaccion(o[1].toString());
            t.setFormapago(o[2].toString());
            t.setFranquicia(o[3].toString());
            t.setDescripcion(o[4].toString());
            t.setReferencia1(o[5].toString());
            t.setFechapago(o[6].toString());
            t.setNumerorecibo(o[7].toString());
            t.setCodigo(new BigInteger(o[8].toString()));
            t.setMensajeerror(o[9].toString());
            t.setCodigoint(o[10].toString());
            t.setIdrecaudo(new Recaudo(new Long(o[11].toString())));

            lstR.add(t);

        }
        return lstR;
    }

    public Transacciones findidrecaudo(Integer idrecaudo) {
        String hql = "SELECT T FROM Transacciones  T WHERE T.idtransaccion = '" + idrecaudo + "'";
        System.out.println("recaudo" + hql);
        return objectFromHQL(hql);
    }

    public List<Transacciones> mostrarDetallesPago(Long idrecaudo) {

        String sql
                = "SELECT "
                + "transacciones.idtransaccion,"
                + "transacciones.numerorecibo,"
                + "transacciones.codtransaccion,"
                + "transacciones.codigo,"
                + "transacciones.mensajeerror,"
                + "transacciones.idrecaudo,"
                + "recaudo.valor,"
                + "recaudo.estado,"
                + "recaudo.log,\n"
                + "recaudo.idbenefactor,"
                + "persona.idpersona ,"
                + "persona.nombres ,"
                + "persona.apellidos ,"
                + "persona.numdocumento as numero_documento,"
                + "recaudo.idbeneficiario,"
                + "beneficiario.td,"
                + "beneficiario.pin,"
                + "beneficiario.nombres_apellidos as nombre_beneficiario\n"
                + " FROM transacciones\n"
                + "join recaudo on transacciones.idrecaudo = recaudo.idrecaudo \n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE  recaudo.idrecaudo= " + idrecaudo + "  "
                + "ORDER BY transacciones.idtransaccion DESC";
        System.out.println("fin transaccion lista " + sql);
        List<Transacciones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Transacciones t = new Transacciones(new Long(o[0].toString()));

            t.setNumerorecibo(o[1].toString());
            t.setCodtransaccion(o[2].toString());
            t.setCodigo(new BigInteger(o[3].toString()));
            t.setMensajeerror(o[4].toString());

            t.setIdrecaudo(new Recaudo(new Long(o[5].toString())));
            t.getIdrecaudo().setValor(new Double(o[6].toString()));
            t.getIdrecaudo().setEstado(o[7].toString());
            //r.setMedioRecaudo(o[7].toString());
            t.getIdrecaudo().setLog(o[8].toString());
            t.getIdrecaudo().setIdbenefactor(new Benefactor(new Long(o[9].toString())));

            t.getIdrecaudo().getIdbenefactor().setIdpersona(new Persona(new Long(o[10].toString())));

            t.getIdrecaudo().getIdbenefactor().getIdpersona().setNombres(o[11].toString());
            t.getIdrecaudo().getIdbenefactor().getIdpersona().setApellidos(o[12].toString());
            t.getIdrecaudo().getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[13].toString()));
            //r.getIdbenefactor().setParentesco(o[4].toString());

            t.getIdrecaudo().setIdbeneficiario(new Beneficiario(new Long(o[14].toString())));
            t.getIdrecaudo().getIdbeneficiario().setTd(o[15].toString());
            t.getIdrecaudo().getIdbeneficiario().setPin(o[16].toString());
            t.getIdrecaudo().getIdbeneficiario().setNombresApellidos(o[17].toString());

            lstR.add(t);
        }

        return lstR;

    }

    public long totalDetallesPago(Long id, String tdoc, String numdoc, String telrec, String valor) {

        String sql
                = "SELECT "
                + "count(recaudo.idrecaudo)"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE recaudo.estado = 'PENDIENTE PAGO' and  recaudo.idbenefactor= " + id + " and beneficiario.pin ='" + numdoc + "'\n"
                + " and recaudo.telefonosms = '" + telrec + "' and recaudo.valor = " + valor + " ";
        System.out.println("fin transaccion " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();

    }

    public long totalDetallesPagoSubdistribuidor(Long idrecaudo) {

        String sql
                = "SELECT "
                + "count(recaudo.idrecaudo)"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE recaudo.estado = 'PENDIENTE PAGO' and  recaudo.idrecaudo= " + idrecaudo + "";

        System.out.println("finalisar recaudo  y termina transaccion " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();

    }

    public long DetallesPagoSubdistribuidor(Long idrecaudo) {

        String sql
                = "SELECT "
                + "count(recaudo.idrecaudo)"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE   recaudo.idrecaudo= " + idrecaudo + "";

        System.out.println("finalisar recaudo  y termina transaccion " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();

    }

    private String CCodigoSeguridadTNPagos(String Reference1,
            String Reference2,
            String Reference3,
            String IdType,
            String MerchantOption2,
            String Amount) {

        String msm = "";
        try {

            String password = Reference1 + Reference2 + Reference3 + IdType + MerchantOption2 + Amount;
            System.out.println("cifrado " + password);
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hashInBytes = md.digest(password.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : hashInBytes) {
                sb.append(String.format("%02x", b));
            }

            msm = sb.toString();
        } catch (Exception e) {

        }
        return msm;

    }

    public long validartipobenefactor(Long idrecaudo) {

        String sql
                = "SELECT "
                + "count(recaudo.idrecaudo)"
                + " FROM recaudo\n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join cuenta on benefactor.idbenefactor = cuenta.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "WHERE   recaudo.idrecaudo= " + idrecaudo + "";

        System.out.println("finalisar recaudo  y termina transaccion " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();

    }

    public long countBuscarTnpagos(String valbusq) {
        String sql = "SELECT count(*)\n"
                + "  FROM  transacciones b\n"
                + "join recaudo on transacciones.idrecaudo = recaudo.idrecaudo \n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + " join transmensajetexto on transmensajetexto.transaccionid = transacciones.idtransaccion\n"
                + "	WHERE to_tsvector(nombre)@@to_tsquery('" + valbusq.replaceAll(" ", "&") + "') \n";
        System.out.println("ciudad" + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Transacciones> buscarFullTextTnpagos(String valBusq, int first, int maxRegLista) {
        String sql = "SELECT *\n"
                + "  FROM  transacciones b\n"
                + "	WHERE to_tsvector(nombre)@@to_tsquery('" + valBusq.replaceAll(" ", "&") + "') \n"
                + " ORDER BY idciudad ASC ";
        return findNative(sql, first, maxRegLista, Ciudad.class);
    }

    public long countTotalTransacciones() {
        String sql = "SELECT "
                + " count(*)"
                + " FROM  transacciones  "
                + " join recaudo on transacciones.idrecaudo = recaudo.idrecaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor "
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario"
                + " join transmensajetexto on transmensajetexto.transaccionid = transacciones.idtransaccion";
        System.out.println("total transacion pagos " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public long countTotalTransaccionesWS() {
        String sql = "SELECT  "
                + " COUNT(*)"
                + " from transacciones  "
                + " join recaudo on transacciones.idrecaudo = recaudo.idrecaudo "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor "
                + " join persona on benefactor.idpersona = persona.idpersona"
                + " join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario"
                + " Where  recaudo.idbenefactor = 1";
        System.out.println("total transacion ws " + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Transacciones> transaccionByIdTNPago(Integer idtransaccion, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "transacciones.idtransaccion,"
                + "transacciones.codtransaccion ,"
                + "transacciones.formapago ,"
                + "transacciones.franquicia,"
                + "transacciones.descripcion ,"
                + "transacciones.referencia1 ,"
                + "transacciones.fechapago,"
                + "transacciones.numerorecibo ,"
                + "transacciones.codigo ,"
                + "transacciones.mensajeerror,"
                + "transacciones.codigoint,"
                + "transacciones.idrecaudo"
                + " from transacciones  "
                + " join transmensajetexto on transmensajetexto.transaccionid = transacciones.idtransaccion\n"
                + " where transacciones.idtransaccion = '" + idtransaccion + "'\n"
                + " ORDER BY transacciones." + attrOrder + " " + ascDesc;
        System.out.println("historia recaudo: " + sql);

        List<Transacciones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Transacciones t = new Transacciones(new Long(o[0].toString()));

            t.setCodtransaccion(o[1].toString());
            t.setFormapago(o[2].toString());
            t.setFranquicia(o[3].toString());
            t.setDescripcion(o[4].toString());
            t.setReferencia1(o[5].toString());
            t.setFechapago(o[6].toString());
            t.setNumerorecibo(o[7].toString());
            t.setCodigo(new BigInteger(o[8].toString()));
            t.setMensajeerror(o[9].toString());
            t.setCodigoint(o[10].toString());
            t.setIdrecaudo(new Recaudo(new Long(o[11].toString())));

            lstR.add(t);

        }
        return lstR;
    }

    public List<Transacciones> TodastransaccionesTNPagos(String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "transacciones.idtransaccion,"
                + "transacciones.codtransaccion ,"
                + "transacciones.formapago ,"
                + "transacciones.franquicia,"
                + "transacciones.descripcion ,"
                + "transacciones.referencia1 ,"
                + "transacciones.fechapago,"
                + "transacciones.numerorecibo ,"
                + "transacciones.codigo ,"
                + "transacciones.mensajeerror,"
                + "transacciones.codigoint,"
                + "transacciones.idrecaudo,"
                + "recaudo.valor"
                + " from transacciones  "
                + " join recaudo on transacciones.idrecaudo = recaudo.idrecaudo\n"
                + " join transmensajetexto on transmensajetexto.transaccionid = transacciones.idtransaccion\n"
                + " ORDER BY transacciones." + attrOrder + " " + ascDesc;
        System.out.println("toda pasarela: " + sql);

        List<Transacciones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Transacciones t = new Transacciones(new Long(o[0].toString()));

            t.setCodtransaccion(o[1].toString());
            t.setFormapago(o[2].toString());
            t.setFranquicia(o[3].toString());
            t.setDescripcion(o[4].toString());
            t.setReferencia1(o[5].toString());
            t.setFechapago(o[6].toString());
            t.setNumerorecibo(o[7].toString());
            t.setCodigo(new BigInteger(o[8].toString()));
            t.setMensajeerror(o[9].toString());
            t.setCodigoint(o[10].toString());
            t.setIdrecaudo(new Recaudo(new Long(o[11].toString())));
            t.getIdrecaudo().setValor(new Double(o[12].toString()));
            lstR.add(t);

        }
        return lstR;
    }

    public List<Transacciones> TodastransaccionesWS(String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "transacciones.idtransaccion,"
                + "transacciones.codtransaccion ,"
                + "transacciones.formapago ,"
                + "transacciones.franquicia,"
                + "transacciones.descripcion ,"
                + "transacciones.referencia1 ,"
                + "transacciones.fechapago,"
                + "transacciones.numerorecibo ,"
                + "transacciones.codigo ,"
                + "transacciones.mensajeerror,"
                + "transacciones.codigoint,"
                + "transacciones.idrecaudo"
                + " from transacciones  "
                + "join recaudo on transacciones.idrecaudo = recaudo.idrecaudo \n"
                + "join benefactor on recaudo.idbenefactor = benefactor.idbenefactor \n"
                + "join persona on benefactor.idpersona = persona.idpersona\n"
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario\n"
                + "Where  recaudo.idbenefactor = 1\n"
                + " ORDER BY transacciones." + attrOrder + " " + ascDesc;
        System.out.println("toda pasarela: " + sql);

        List<Transacciones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Transacciones t = new Transacciones(new Long(o[0].toString()));

            t.setCodtransaccion(o[1].toString());
            t.setFormapago(o[2].toString());
            t.setFranquicia(o[3].toString());
            t.setDescripcion(o[4].toString());
            t.setReferencia1(o[5].toString());
            t.setFechapago(o[6].toString());
            t.setNumerorecibo(o[7].toString());
            t.setCodigo(new BigInteger(o[8].toString()));
            t.setMensajeerror(o[9].toString());
            t.setCodigoint(o[10].toString());
            t.setIdrecaudo(new Recaudo(new Long(o[11].toString())));

            lstR.add(t);

        }
        return lstR;
    }

    public void acttransaccion(
            String idrecaudo,
            String log,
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
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = "UPDATE transacciones SET "
                    + "codtransaccion = '" + codigotransaccion + "',"
                    + "formapago = '" + formaPago + "',"
                    + "franquicia = '" + franquicia + "',"
                    + "descripcion = '" + descripcion + "',"
                    + "referencia1 = '" + Referencia1 + "',"
                    + "fechapago = '" + fechaPago + "',"
                    + "numerorecibo = '" + reciboPago + "',"
                    + "codigo = '" + codigo + "',"
                    + "mensajeerror = '" + mensaje + "',"
                    + "codigoint = '" + log + "'"
                    + "where idrecaudo = '" + idrecaudo + "'";

            System.out.println("insert  transaccion: " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }
}
