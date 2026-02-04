/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.facade.entity;

import com.tncity.config.ParamFacade;
import com.tncity.config.pojoaux.PasarelasPagosConfig;
import com.tncity.facade.general.AbstractFacade;
import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Cuenta;
import com.tncity.jpa.pojo.Pasarelapago;
import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Recaudo;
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
public class CuentaFacade extends AbstractFacade<Cuenta> {

    @PersistenceUnit
    private EntityManagerFactory emf;

    @EJB
    ParamFacade paramFacade;

    @EJB
    BeneficiarioFacade beneficiarioFacade;

    @EJB
    BenefactorFacade benefactorFacade;

    @EJB
    RecaudoFacade recaudoFacade;

    @EJB
    CuentaFacade cuentaFacade;

    @EJB
    MovimientosFacade movimientosFacade;

    @Override
    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public CuentaFacade() {
        super(Cuenta.class);
    }

    @Override
    protected String[] attrsQueryLight() {
        String[] attrs = {"idcuenta", "valEntradas", "valSalidas", "valSaldo", "isActiva", " idbenefactor", " valcomision", "idpasarela"};
        return attrs;
    }

    @Override
    protected String[] attrFullTextCriteria() {
        String[] attrs = {"idcuenta", "valEntradas", "valSalidas", "valSaldo", "isActiva", " idbenefactor", " valcomision", "idpasarela"};
        return attrs;
    }

    @Override
    protected Cuenta parseObject(Object[] o) {
        Cuenta p = new Cuenta((Integer) o[0]);
        p.setValEntradas((Double) o[1]);
        p.setValSalidas((Double) o[2]);
        p.setValSaldo((Double) o[3]);
        p.setValcomision((Double) o[4]);
        p.setIdbenefactor(new Benefactor());
        p.setIdpasarela(new Pasarelapago((Integer) o[5]));
        return p;
    }

    @Override
    public void create(Cuenta obj, StringBuilder err) {
        createGeneral(obj, err);
    }

    @Override
    public void edit(Cuenta obj, StringBuilder err) {
        editGeneral(obj, err);
    }

    @Override
    public void delete(Object idcuenta, StringBuilder err) {
        deleteGeneral(idcuenta, err);
    }

    public void createcuenta(Cuenta obj, Long benefactor, StringBuilder err) {

        Recaudo r = recaudoFacade.validabeneficiarios(benefactor);
        
        beginTransaction();
        try {
            SessionImpl sess = getSess();
            if (r == null) {
                Cuenta c = new Cuenta();
                c.setIdbenefactor(new Benefactor(benefactor));
                c.setIdpasarela(new Pasarelapago(new Integer(RecaudoFacade.MEDIO_ELECTRONICO)));
                c.setIsActiva(true);
                c.setValSaldo(0);
                c.setValcomision(obj.getValcomision());
                c.setValEntradas(0);
                c.setValSalidas(0);
                sess.save(c);

                String sqld = "Update benefactor  set "
                        + " cuenta = 'TRUE',"
                        + " perfil = 'subdistribuidor'"
                        + " where idbenefactor = '" + benefactor + "'";
                System.out.println("resultado " + sqld);
                System.out.println("actualiza cuenta: " + sqld);
                sess.createSQLQuery(sqld).executeUpdate();

            }

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

    }

    public Cuenta findByIdCuenta(String idcuenta) {
        String hql = "SELECT * FROM Cuenta WHERE idcuenta='" + idcuenta + "'";
        return objectFromHQL(hql);
    }

    public List<Cuenta> CuentasIDBenefactor(String idbenefactor, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "cuenta.idcuenta,"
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
                + "cuenta.valcomision,"
                + "cuenta.idpasarela,"
                + "pasarelapago.nombre"
                + " FROM cuenta  "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " join pasarelapago on cuenta.idpasarela = pasarelapago.idpasarela  "
                + " WHERE cuenta.idbenefactor = '" + idbenefactor + "' "
                + " ORDER BY cuenta." + attrOrder + " " + ascDesc;
        System.out.println("listado " + sql);

        List<Cuenta> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Cuenta b = new Cuenta(new Integer(o[0].toString()));
            b.setValEntradas(new Double(o[1].toString()));
            b.setValSalidas(new Double(o[2].toString()));
            b.setValSaldo(new Double(o[3].toString()));
            b.setIsActiva(new Boolean(o[4].toString()));
            b.setIdbenefactor(new Benefactor(new Long(o[5].toString())));
            b.getIdbenefactor().setIdpersona(new Persona(new Long(o[6].toString())));
            b.getIdbenefactor().getIdpersona().setNombres((String) o[8].toString());
            b.getIdbenefactor().getIdpersona().setApellidos((String) o[9].toString());
            b.getIdbenefactor().getIdpersona().setTipodocumento(o[10].toString());
            b.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[11].toString()));
            b.setValcomision(new Double(o[12].toString()));

            b.setIdpasarela(new Pasarelapago(new Integer(o[13].toString())));
            b.getIdpasarela().setNombre(o[14].toString());
            lstR.add(b);

        }
        return lstR;
    }

    public long countBuscarIdBen(Integer idbenefactor) {
        String sql = "SELECT "
                + "count(*)"
                + " FROM cuenta  "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " WHERE benefactor.idpersona = '" + idbenefactor + "' ";
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public long countBenCuentas() {
        String sql = "SELECT "
                + "count(*)"
                + " FROM cuenta  "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  ";
        System.out.println("toda cuenta" + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Cuenta> TodascuentasBenefactor(String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + "cuenta.idcuenta,"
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
                + "cuenta.valcomision,"
                + "cuenta.idpasarela,"
                + "pasarelapago.nombre"
                + " FROM cuenta  "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " join pasarelapago on cuenta.idpasarela = pasarelapago.idpasarela  "
                + " ORDER BY cuenta." + attrOrder + " " + ascDesc;
        System.out.println("listado " + sql);

        List<Cuenta> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Cuenta b = new Cuenta(new Integer(o[0].toString()));
            b.setValEntradas(new Double(o[1].toString()));
            b.setValSalidas(new Double(o[2].toString()));
            b.setValSaldo(new Double(o[3].toString()));
            b.setIsActiva(new Boolean(o[4].toString()));
            b.setIdbenefactor(new Benefactor(new Long(o[5].toString())));
            b.getIdbenefactor().setIdpersona(new Persona(new Long(o[6].toString())));
            b.getIdbenefactor().getIdpersona().setNombres((String) o[8].toString());
            b.getIdbenefactor().getIdpersona().setApellidos((String) o[9].toString());
            b.getIdbenefactor().getIdpersona().setTipodocumento(o[10].toString());
            b.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[11].toString()));
            b.setValcomision(new Double(o[12].toString()));

            b.setIdpasarela(new Pasarelapago(new Integer(o[13].toString())));
            b.getIdpasarela().setNombre(o[14].toString());

            lstR.add(b);

        }
        return lstR;
    }

    public long countBuscar(String valbusq) {
        String sql = "SELECT COUNT(cuenta.idcuenta)"
                + " FROM cuenta\n"
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + "	WHERE to_tsvector(cuenta.idcuenta ||' '||persona.nombres||' '||persona.apellidos||' '||persona.numdocumento \n"
                + ")@@to_tsquery('" + valbusq.replaceAll(" ", "&") + "') \n";
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Cuenta> buscarFullText(String valBusq, int first, int maxRegLista) {

        String sql = "SELECT "
                + "cuenta.idcuenta,"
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
                + "cuenta.valcomision,"
                + "cuenta.idpasarela,"
                + "pasarelapago.nombre"
                + " FROM cuenta  "
                + "join benefactor on cuenta.idbenefactor = benefactor.idbenefactor "
                + " join persona  on benefactor.idpersona = persona.idpersona  "
                + " join pasarelapago on cuenta.idpasarela = pasarelapago.idpasarela  "
                + "WHERE to_tsvector(cuenta.idcuenta||' '||persona.apellidos||' '||persona.nombres ||' '|| persona.numdocumento\n"
                + " )@@to_tsquery('" + valBusq.replaceAll(" ", "&") + "') "
                + "ORDER BY cuenta.idcuenta DESC";

        List<Cuenta> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Cuenta b = new Cuenta(new Integer(o[0].toString()));
            b.setValEntradas(new Double(o[1].toString()));
            b.setValSalidas(new Double(o[2].toString()));
            b.setValSaldo(new Double(o[3].toString()));
            b.setIsActiva(new Boolean(o[4].toString()));
            b.setIdbenefactor(new Benefactor(new Long(o[5].toString())));
            b.getIdbenefactor().setIdpersona(new Persona(new Long(o[6].toString())));
            b.getIdbenefactor().getIdpersona().setNombres((String) o[8].toString());
            b.getIdbenefactor().getIdpersona().setApellidos((String) o[9].toString());
            b.getIdbenefactor().getIdpersona().setTipodocumento(o[10].toString());
            b.getIdbenefactor().getIdpersona().setNumdocumento(new BigInteger(o[11].toString()));
            b.setValcomision(new Double(o[12].toString()));

            b.setIdpasarela(new Pasarelapago(new Integer(o[13].toString())));
            b.getIdpasarela().setNombre(o[14].toString());
            lstR.add(b);
        }

        return lstR;
    }

    public Cuenta findByIDBenefactor(String nombre) {
        String hql = "SELECT C FROM Cuenta C WHERE  C.idbenefactor = '" + nombre + "'";
        return objectFromHQL(hql);
    }

    public Cuenta findByIdBen(long idcuenta) {
        String hql = "SELECT C "
                + "  FROM Cuenta C "
                + " WHERE C.idcuenta='" + idcuenta + "'";
        System.out.println("datos cuenta " + hql);
        return objectFromHQL(hql);

    }

    public Cuenta findByCuentaId(Long idbenefactor) {

        String hql = "SELECT c FROM Cuenta c  "
                + " where c.idbenefactor.idbenefactor = " + idbenefactor + "";
        System.out.println("benefactor " + hql);
        return objectFromHQL(hql);
    }

    public Double SaldoCuentaId(Long idbenefactor) {

        String hql = "SELECT c.valSaldo FROM Cuenta c  "
                + " where c.idbenefactor.idbenefactor = " + idbenefactor + "";
        System.out.println("benefactor " + hql);
        return numFromHQL(hql, new Double("0"));
    }

    public Double SaldoComision(Long idbenefactor) {

        String hql = "SELECT c.valcomision FROM Cuenta c  "
                + " where c.idbenefactor.idbenefactor = " + idbenefactor + "";
        System.out.println("benefactor " + hql);
        return numFromHQL(hql, new Double("0"));
    }

    public void editcuenta(Cuenta obj, Long idbenefactor, StringBuilder err) {

        Cuenta c = findByIdBen(obj.getIdcuenta());
        beginTransaction();
        try {
            SessionImpl sess = getSess();

            c.setIdcuenta(obj.getIdcuenta());
            c.setIdbenefactor(new Benefactor(idbenefactor));
            c.setIsActiva(obj.getIsActiva());
            c.setValcomision(obj.getValcomision());
            sess.update(SerialClone.clone(c));

            String sqld = "Update benefactor  set "
                    + " cuenta = " + obj.getIsActiva() + ","
                    + " perfil = 'subdistribuidor'"
                    + " where idbenefactor = '" + idbenefactor + "'";

            System.out.println("actualiza cuenta: " + sqld);
            sess.createSQLQuery(sqld).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public void actualizarcuenta(Cuenta cuenta, Long idbenefactor, Double saldo, Double salidas, Double entradas, SessionImpl sess, StringBuilder err) {

        Cuenta c = findByIdBen(cuenta.getIdcuenta());
        beginTransaction();
        try {
            sess = getSess();

            boolean ca = true;
            if (c.getIsActiva() == ca) {
                String sql = "UPDATE cuenta "
                        + "    SET val_entradas ='" + entradas + "',"
                        + "        val_salidas ='" + salidas + "',"
                        + "        val_saldo ='" + saldo + "',"
                        + "        is_activa = 'true' "
                        + " WHERE idcuenta= '" + c.getIdcuenta() + "'"
                        + " And idbenefactor = '" + idbenefactor + "'";

                System.out.println("actualiza cuenta: " + sql);
                sess.createSQLQuery(sql).executeUpdate();
            }
            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public Cuenta Pasareladia() {

        String hql = "SELECT C "
                + "  FROM Cuenta C ";

        System.out.println("datos cuenta " + hql);
        return objectFromHQL(hql);

    }

    public Cuenta Pasareladeldia(String idbenefactor) {

        String hql = "SELECT C "
                + "  FROM Cuenta C "
                + " WHERE idbenefactor= '" + idbenefactor + "'";
        System.out.println("datos cuenta " + hql);
        return objectFromHQL(hql);

    }

    public Cuenta findEstadoBenefactorId(Long idbenefactor) {

        String hql = "SELECT c FROM Cuenta c  "
                + " where c.idbenefactor.idbenefactor = " + idbenefactor + ""
                + "and c.isActiva = 'TRUE'"
                + "and c.idbenefactor.isActivo = 'TRUE'"
                + "and c.idbenefactor.perfil = 'TRUE'"
                + ""
                + "";
        System.out.println("subdistribuidor estado " + hql);
        return objectFromHQL(hql);
    }

    public Cuenta findFamSubistId(Long idbenefactor) {

        String hql = "SELECT c FROM Cuenta c  "
                + " where c.idbenefactor.idbenefactor = " + idbenefactor + ""
                + "and c.isActiva = 'TRUE'"
                + "and c.idbenefactor.isActivo = 'TRUE'";
        System.out.println("familiar existe " + hql);
        return objectFromHQL(hql);
    }

    public void sincronisarCuenta(Long idbenefactor, String cuenta, StringBuilder err) {

        Double saldo = movimientosFacade.SaldoCuentaId(idbenefactor);
        Double salidas = movimientosFacade.SaldoCuentaIdSALIDA(idbenefactor);
        Double entradas = movimientosFacade.SaldoCuentaIdENTRADA(idbenefactor);

        cuentaFacade.actcuenta(cuenta, idbenefactor, saldo, salidas, entradas, err);
    }
    
    
    public void actcuenta(String cuenta, Long idbenefactor, Double saldo, Double salidas, Double entradas, StringBuilder err) {

        

        
        Cuenta c = findByIdBen(new Long(cuenta));
        beginTransaction();
        try {
             SessionImpl sess = getSess();

            boolean ca = true;
            if (c.getIsActiva() == ca) {
                String sql = "UPDATE cuenta "
                        + "    SET val_entradas ='" + entradas + "',"
                        + "        val_salidas ='" + salidas + "',"
                        + "        val_saldo ='" + saldo + "',"
                        + "        is_activa = 'true' "
                        + " WHERE idcuenta= '" + c.getIdcuenta() + "'"
                        + " And idbenefactor = '" + idbenefactor + "'";

                System.out.println("actualiza cuenta: " + sql);
                sess.createSQLQuery(sql).executeUpdate();
            }
            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

}
