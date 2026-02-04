/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.facade.entity;

import com.tncity.facade.general.AbstractFacade;
import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Cuenta;
import com.tncity.jpa.pojo.Cuentamovimiento;
import com.tncity.jpa.pojo.Pasarelapago;
import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Usuario;
import com.tncity.util.SerialClone;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;
import org.hibernate.impl.SessionImpl;

@Stateless
public class MovimientosFacade extends AbstractFacade<Cuentamovimiento> {

    public static final String ENTRADA_MOVIMIENTO = "Movimiento De Entrada";
    public static final String ANULACION_MOVIMIENTO = "Ninguna";
    public static final String PATH = "Ninguna";
    @PersistenceUnit
    private EntityManagerFactory emf;

    @EJB
    CuentaFacade cuentaFacade;

    @Override
    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public MovimientosFacade() {
        super(Cuentamovimiento.class);
    }

    @Override
    protected String[] attrsQueryLight() {
        String[] attrs = {"idmovimiento", "valor", "tipo", "observaciones", "pathAdjunto", "estado",
            "observacionesAnulación", "updatedAt", "createdAt", "idcuenta", "idrecaudo", "idusuarioCreated",
            "idusuarioUpdated"

        };
        return attrs;
    }

    @Override
    protected String[] attrFullTextCriteria() {
        String[] attrs = {"idmovimiento", "valor", "tipo", "observaciones", "pathAdjunto", "estado",
            "observacionesAnulación", "updatedAt", "createdAt", "idcuenta", "idrecaudo", "idusuarioCreated",
            "idusuarioUpdated"

        };
        return attrs;
    }

    @Override
    protected Cuentamovimiento parseObject(Object[] o) {
        Cuentamovimiento p = new Cuentamovimiento((Long) o[0]);
        p.setValor((Double) o[1]);
        p.setTipo((String) o[2]);
        p.setObservaciones((String) o[3]);
        p.setPathAdjunto((String) o[4]);
        p.setEstado((String) o[5]);
        p.setObservacionesAnulacion((String) o[6]);
        p.setUpdatedAt((Date) o[7]);
        p.setCreatedAt((Date) o[8]);
        p.setIdcuenta(new Cuenta((Integer) o[9]));
        p.setIdrecaudo(new Recaudo((Long) o[10]));
        p.setIdusuarioCreated(new Usuario((Integer) o[11]));
        p.setIdusuarioUpdated(new Usuario((Integer) o[12]));

        return p;
    }

    @Override
    public void create(Cuentamovimiento obj, StringBuilder err) {
        createGeneral(obj, err);
    }

    public void createmovimiento(Cuentamovimiento obj, Long idcuenta, Long idbenefator, StringBuilder err) {

        Double saldo = cuentaFacade.SaldoComision(idbenefator);

        Double valorcomision = obj.getValor() * saldo / 100;

        Double totalcomision = obj.getValor() + valorcomision;

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = "Insert into  cuentamovimiento ("
                    + "valor,"
                    + "tipo,"
                    + "observaciones,"
                    + "path_adjunto,"
                    + "estado,"
                    + "observaciones_anulacion,"
                    + "updated_at,"
                    + "idusuario_updated,"
                    + "created_at,"
                    + "idusuario_created,"
                    + "idcuenta"
                    + ") values ("
                    + "'" + totalcomision + "',"
                    + "'ENTRADA',"
                    + "'" + MovimientosFacade.ENTRADA_MOVIMIENTO + "',"
                    + "'" + MovimientosFacade.PATH + "',"
                    + "'VALIDO',"
                    + "'" + MovimientosFacade.ANULACION_MOVIMIENTO + "',"
                    + "'" + new Date() + "',"
                    + "'" + UsuarioFacade.USUARIO_SYS + "',"
                    + "'" + new Date() + "',"
                    + "'" + UsuarioFacade.USUARIO_SYS + "',"
                    + "'" + idcuenta + "' )";

            System.out.println("insert  pasarela: " + sql);
            sess.createSQLQuery(sql).executeUpdate();
            
            
            
                String sqld = "Update cuenta set "
                    + "val_saldo = '" + totalcomision + "'"
                    + " where idcuenta = '" + idcuenta + "'";
                 

            System.out.println("actualiza cuenta: " + sql);
            sess.createSQLQuery(sqld).executeUpdate();
            
            
            

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

    }

    @Override
    public void edit(Cuentamovimiento obj, StringBuilder err) {
        editGeneral(obj, err);
    }

    @Override
    public void delete(Object idcuenta, StringBuilder err) {
        deleteGeneral(idcuenta, err);
    }

    public long totalmovimientosIDB(String idbenefactor, String idcuenta) {
        String sql = "SELECT "
                + " count(*)"
                + " FROM cuentamovimiento  "
                + " join cuenta on cuentamovimiento.idcuenta = cuenta.idcuenta "
                + " join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " WHERE cuenta.idbenefactor = '" + idbenefactor + "' "
                + " AND cuenta.idcuenta = '" + idcuenta + "' ";
        System.out.println("toda cuenta" + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Cuentamovimiento> CuentasIDMovimiento(String idbenefactor, String idcuenta, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "cuentamovimiento.idmovimiento,"
                + "cuentamovimiento.valor,"
                + "cuentamovimiento.tipo,"
                + "cuentamovimiento.observaciones,"
                + "cuentamovimiento.estado,"
                + "cuentamovimiento.observaciones_anulacion,"
                + "cuentamovimiento.idcuenta,"
                + "cuenta.val_entradas,"
                + "cuenta.val_salidas,"
                + "cuenta.val_saldo,"
                + "cuenta.is_activa,"
                + "cuenta.idbenefactor,"
                + "benefactor.idpersona,"
                + "persona.idpersona,"
                + "persona.nombres,"
                + "persona.apellidos,"
                + "persona.tipodocumento,"
                + "persona.numdocumento,"
                + "cuentamovimiento.created_at,"
                + "cuenta.valcomision"
                + " FROM cuentamovimiento  "
                + "join cuenta on cuentamovimiento.idcuenta = cuenta.idcuenta "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " WHERE cuenta.idbenefactor = '" + idbenefactor + "' "
                + " AND cuenta.idcuenta = '" + idcuenta + "' "
                + " ORDER BY cuenta." + attrOrder + " " + ascDesc;
        System.out.println("listado " + sql);

        List<Cuentamovimiento> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Cuentamovimiento b = new Cuentamovimiento(new Long(o[0].toString()));

            b.setValor(new Double(o[1].toString()));
            b.setTipo(o[2].toString());
            b.setObservaciones(o[3].toString());
            b.setEstado(o[4].toString());
            b.setObservacionesAnulacion(o[5].toString());
            b.setIdcuenta(new Cuenta(new Integer(o[6].toString())));

            b.getIdcuenta().setValEntradas(new Double(o[7].toString()));
            b.getIdcuenta().setValSalidas(new Double(o[8].toString()));
            b.getIdcuenta().setValSaldo(new Double(o[9].toString()));
            b.getIdcuenta().setIsActiva(new Boolean(o[10].toString()));
            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[11].toString())));

            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[12].toString())));
            b.getIdcuenta().getIdbenefactor().setIdpersona(new Persona(new Long(o[13].toString())));
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNombres((String) o[14].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setApellidos((String) o[15].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setTipodocumento(o[16].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[17].toString()));

            b.getIdcuenta().setValcomision(new Double(o[19].toString()));

            b.setCreatedAt((Date) o[18]);
            lstR.add(b);

        }
        return lstR;
    }

    public List<Cuentamovimiento> CuentasIDMovimientodet(String idbenefactor, String idcuenta, String idmovimiento, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "cuentamovimiento.idmovimiento,"
                + "cuentamovimiento.valor,"
                + "cuentamovimiento.tipo,"
                + "cuentamovimiento.observaciones,"
                + "cuentamovimiento.estado as estado_movimiento,"
                + "cuentamovimiento.observaciones_anulacion,"
                + "cuentamovimiento.idcuenta,"
                + "cuenta.val_entradas,"
                + "cuenta.val_salidas,"
                + "cuenta.val_saldo,"
                + "cuenta.is_activa,"
                + "cuenta.idbenefactor,"
                + "benefactor.idpersona,"
                + "persona.idpersona,"
                + "persona.nombres,"
                + "persona.apellidos,"
                + "persona.tipodocumento,"
                + "persona.numdocumento,"
                + "cuenta.valcomision"
                + " FROM cuentamovimiento  "
                + "join cuenta on cuentamovimiento.idcuenta = cuenta.idcuenta "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " WHERE cuenta.idbenefactor = '" + idbenefactor + "' "
                + " AND cuenta.idcuenta = '" + idcuenta + "' "
                + " AND cuentamovimiento.idmovimiento = '" + idmovimiento + "' "
                + " ORDER BY cuenta." + attrOrder + " " + ascDesc;
        System.out.println("listado " + sql);

        List<Cuentamovimiento> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Cuentamovimiento b = new Cuentamovimiento(new Long(o[0].toString()));

            b.setValor(new Double(o[1].toString()));
            b.setTipo(o[2].toString());
            b.setObservaciones(o[3].toString());
            b.setEstado(o[4].toString());
            b.setObservacionesAnulacion(o[5].toString());
            b.setIdcuenta(new Cuenta(new Integer(o[6].toString())));

            b.getIdcuenta().setValEntradas(new Double(o[7].toString()));
            b.getIdcuenta().setValSalidas(new Double(o[8].toString()));
            b.getIdcuenta().setValSaldo(new Double(o[9].toString()));
            b.getIdcuenta().setIsActiva(new Boolean(o[10].toString()));
            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[11].toString())));

            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[12].toString())));
            b.getIdcuenta().getIdbenefactor().setIdpersona(new Persona(new Long(o[13].toString())));
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNombres((String) o[14].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setApellidos((String) o[15].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setTipodocumento(o[16].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[17].toString()));
            b.getIdcuenta().setValcomision(new Double(o[18].toString()));
            lstR.add(b);

        }
        return lstR;
    }

    public List<Cuentamovimiento> CuentasMovimientodatos(String idbenefactor, String idcuenta, String idmovimiento, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "cuentamovimiento.idmovimiento,"
                + "cuentamovimiento.valor,"
                + "cuentamovimiento.tipo,"
                + "cuentamovimiento.observaciones,"
                + "cuentamovimiento.estado as estado_movimiento,"
                + "cuentamovimiento.observaciones_anulacion,"
                + "cuentamovimiento.idcuenta,"
                + "cuenta.val_entradas,"
                + "cuenta.val_salidas,"
                + "cuenta.val_saldo,"
                + "cuenta.is_activa,"
                + "cuenta.idbenefactor,"
                + "benefactor.idpersona,"
                + "persona.idpersona,"
                + "persona.nombres,"
                + "persona.apellidos,"
                + "persona.tipodocumento,"
                + "persona.numdocumento,"
                + "cuenta.valcomision"
                + " FROM cuentamovimiento  "
                + "join cuenta on cuentamovimiento.idcuenta = cuenta.idcuenta "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " WHERE cuenta.idbenefactor = '" + idbenefactor + "' "
                + " AND cuenta.idcuenta = '" + idcuenta + "' "
                + " AND cuentamovimiento.idmovimiento = '" + idmovimiento + "' "
                + " ORDER BY cuenta." + attrOrder + " " + ascDesc;
        System.out.println("listado movimientos " + sql);

        List<Cuentamovimiento> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Cuentamovimiento b = new Cuentamovimiento(new Long(o[0].toString()));

            b.setValor(new Double(o[1].toString()));
            b.setTipo(o[2].toString());
            b.setObservaciones(o[3].toString());
            b.setEstado(o[4].toString());
            b.setObservacionesAnulacion(o[5].toString());
            b.setIdcuenta(new Cuenta(new Integer(o[6].toString())));

            b.getIdcuenta().setValEntradas(new Double(o[7].toString()));
            b.getIdcuenta().setValSalidas(new Double(o[8].toString()));
            b.getIdcuenta().setValSaldo(new Double(o[9].toString()));
            b.getIdcuenta().setIsActiva(new Boolean(o[10].toString()));
            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[11].toString())));

            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[12].toString())));
            b.getIdcuenta().getIdbenefactor().setIdpersona(new Persona(new Long(o[13].toString())));
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNombres((String) o[14].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setApellidos((String) o[15].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setTipodocumento(o[16].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[17].toString()));
            b.getIdcuenta().setValcomision(new Double(o[18].toString()));
            lstR.add(b);

        }
        return lstR;
    }

    public List<Cuentamovimiento> DatosCuentaRecaudo(String idbenefactor, String idcuenta, String idmovimiento, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "cuentamovimiento.idmovimiento,"
                + "cuentamovimiento.valor,"
                + "cuentamovimiento.tipo,"
                + "cuentamovimiento.observaciones,"
                + "cuentamovimiento.estado as estado_movimiento,"
                + "cuentamovimiento.observaciones_anulacion,"
                + "cuentamovimiento.idcuenta,"
                + "cuenta.val_entradas,"
                + "cuenta.val_salidas,"
                + "cuenta.val_saldo,"
                + "cuenta.is_activa,"
                + "cuenta.idbenefactor,"
                + "benefactor.idpersona,"
                + "persona.idpersona,"
                + "persona.nombres,"
                + "persona.apellidos,"
                + "persona.tipodocumento,"
                + "persona.numdocumento,"
                + "cuentamovimiento.idrecaudo,"
                + "recaudo.valor,"
                + "recaudo.estado,"
                + "recaudo.establecimiento,"
                + "recaudo.cod_pago,"
                + "recaudo.idpasarela ,"
                + "pasarelapago.nombre ,"
                + "recaudo.idbeneficiario ,"
                + "beneficiario.nombres_apellidos ,"
                + "cuenta.valcomision"
                + " FROM cuentamovimiento  "
                + "join cuenta on cuentamovimiento.idcuenta = cuenta.idcuenta "
                + "join recaudo on cuentamovimiento.idrecaudo = recaudo.idrecaudo "
                + "join pasarelapago on recaudo.idpasarela = pasarelapago.idpasarela "
                + "join beneficiario on recaudo.idbeneficiario = beneficiario.idbeneficiario "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " WHERE cuenta.idbenefactor = '" + idbenefactor + "' "
                + " AND cuenta.idcuenta = '" + idcuenta + "' "
                + " AND cuentamovimiento.idmovimiento = '" + idmovimiento + "' "
                + " ORDER BY cuenta." + attrOrder + " " + ascDesc;
        System.out.println("listado movimientos " + sql);

        List<Cuentamovimiento> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Cuentamovimiento b = new Cuentamovimiento(new Long(o[0].toString()));

            b.setValor(new Double(o[1].toString()));
            b.setTipo(o[2].toString());
            b.setObservaciones(o[3].toString());
            b.setEstado(o[4].toString());
            b.setObservacionesAnulacion(o[5].toString());
            b.setIdcuenta(new Cuenta(new Integer(o[6].toString())));

            b.getIdcuenta().setValEntradas(new Double(o[7].toString()));
            b.getIdcuenta().setValSalidas(new Double(o[8].toString()));
            b.getIdcuenta().setValSaldo(new Double(o[9].toString()));
            b.getIdcuenta().setIsActiva(new Boolean(o[10].toString()));
            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[11].toString())));

            b.getIdcuenta().setIdbenefactor(new Benefactor(new Long(o[12].toString())));
            b.getIdcuenta().getIdbenefactor().setIdpersona(new Persona(new Long(o[13].toString())));
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNombres((String) o[14].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setApellidos((String) o[15].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setTipodocumento(o[16].toString());
            b.getIdcuenta().getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[17].toString()));

            b.setIdrecaudo(new Recaudo((new Long(o[18].toString()))));
            b.getIdrecaudo().setValor(new Double(o[19].toString()));

            b.getIdrecaudo().setEstado(o[20].toString());
            b.getIdrecaudo().setEstablecimiento(o[21].toString());
            b.getIdrecaudo().setCodPago(o[22].toString());
            b.getIdrecaudo().setIdpasarela(new Pasarelapago(new Integer(o[23].toString())));
            b.getIdrecaudo().getIdpasarela().setNombre(o[24].toString());

            b.getIdrecaudo().setIdbeneficiario(new Beneficiario(new Long(o[25].toString())));
            b.getIdrecaudo().getIdbeneficiario().setNombresApellidos(o[26].toString());
            b.getIdcuenta().setValcomision(new Double(o[27].toString()));
            lstR.add(b);

        }
        return lstR;
    }

    public Double SaldoCuentaId(Long idbenefactor) {

        String sql = " SELECT SUM(CASE WHEN tipo = 'ENTRADA' THEN valor ELSE 0 END) - SUM(CASE WHEN tipo = 'SALIDA' THEN valor ELSE 0 END) + SUM(CASE WHEN estado = 'ANULADO' THEN valor ELSE 0 END)SALDO "
                + "  FROM Cuentamovimiento  "
                + "  JOIN cuenta on cuentamovimiento.idcuenta = cuenta.idcuenta"
                + "  JOIN benefactor on cuenta.idbenefactor = benefactor.idbenefactor"
                + "  where benefactor.idbenefactor = " + idbenefactor + ""
                + "  group by cuenta.valcomision";

        System.out.println("benefactor " + sql);
        return numFromSQL(sql, new Double("0"));
    }

    public Double SaldoCuentaIdSALIDA(Long idbenefactor) {

        String hql = " SELECT SUM(CASE WHEN tipo = 'SALIDA' THEN valor ELSE 0 END) - SUM(CASE WHEN estado = 'ANULADO' THEN valor ELSE 0 END) FROM Cuentamovimiento cm  "
                + "  where cm.idcuenta.idbenefactor = " + idbenefactor + "";
           
        System.out.println("benefactor " + hql);
        return numFromHQL(hql, new Double("0"));
    }

    public Double SaldoCuentaIdENTRADA(Long idbenefactor) {

        String hql = " SELECT SUM(cm.valor) FROM Cuentamovimiento cm  "
                + "  where cm.idcuenta.idbenefactor = " + idbenefactor + ""
                + " and tipo = 'ENTRADA'";
        System.out.println("benefactor " + hql);
        return numFromHQL(hql, new Double("0"));
    }
}
