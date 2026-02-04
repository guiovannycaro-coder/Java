/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.facade.entity;

import com.tncity.facade.general.AbstractFacade;
import com.tncity.jpa.pojo.Benefactor;

import com.tncity.jpa.pojo.Promocion;
import com.tncity.jpa.pojo.Promociones;
import com.tncity.jpa.pojo.Recaudopromo;

import java.math.BigInteger;
import java.text.DateFormat;
import java.text.ParseException;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;
import org.hibernate.impl.SessionImpl;

@Stateless
public class PromocionesFacade extends AbstractFacade<Promociones> {

    @PersistenceUnit
    private EntityManagerFactory emf;

    @EJB
    PromocionFacade promocionFacade;

    @EJB
    BenefactorFacade benefactorFacade;

    @EJB
    RecaudopromoFacade recaudopromoFacade;

    @EJB
    RecaudoFacade recaudoFacade;

    List<Promociones> lstPromociones = new ArrayList<>();

    public List<Promociones> getLstPromociones() {
        return lstPromociones;
    }

    public void setLstPromociones(List<Promociones> lstPromociones) {
        this.lstPromociones = lstPromociones;
    }

    @Override
    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public PromocionesFacade() {
        super(Promociones.class);
    }

    @Override
    protected String[] attrsQueryLight() {
        String[] attrs = {
            "idpromociones",
            "idpromocion",
            "tipo_valor",
            "valor_promocion",
            "fecha_inicial",
            "fecha_final",
            "estado",
            "observacion",
            "cero",
            "uno",
            "dos",
            "tres",
            "cuatro",
            "cinco",
            "seis",
            "siete",
            "ocho",
            "nueve",
            "tipo_aplicadesde",
            "aplicadesde"
        };
        return attrs;
    }

    @Override
    protected String[] attrFullTextCriteria() {
        String[] attrs = {
            "idpromociones",
            "idpromocion",
            "tipo_valor",
            "valor_promocion",
            "fecha_inicial",
            "fecha_final",
            "estado",
            "observacion",
            "cero",
            "uno",
            "dos",
            "tres",
            "cuatro",
            "cinco",
            "seis",
            "siete",
            "ocho",
            "nueve",
            "tipo_aplicadesde",
            "aplicadesde"
        };
        return attrs;
    }

    @Override
    protected Promociones parseObject(Object[] o) {
        Promociones p = new Promociones((Integer) o[0]);
        p.setIdpromocion(new Promocion(new Integer(o[1].toString())));
        p.setTipoValor(o[2].toString());
        p.setValorPromocion(o[3].toString());
        p.setFechaInicial((Date) o[4]);
        p.setFechaFinal((Date) o[5]);
        p.setEstado(new Boolean(o[6].toString()));
        p.setObservacion(o[7].toString());
        p.setCero(new Boolean(o[8].toString()));
        p.setUno(new Boolean(o[9].toString()));
        p.setDos(new Boolean(o[10].toString()));
        p.setTres(new Boolean(o[11].toString()));
        p.setCuatro(new Boolean(o[12].toString()));
        p.setCinco(new Boolean(o[13].toString()));
        p.setSeis(new Boolean(o[14].toString()));
        p.setSiete(new Boolean(o[15].toString()));
        p.setOcho(new Boolean(o[16].toString()));
        p.setNueve(new Boolean(o[17].toString()));
        p.setTipoAplicadesde(o[18].toString());
        p.setAplicadesde(o[19].toString());
        return p;
    }

    @Override
    public void delete(Object idpromocion, StringBuilder err) {
        deleteGeneral(idpromocion, err);
    }

    public long countTotalPromociones() {
        String sql = "SELECT "
                + "count(*)"
                + " FROM promociones  ";

        System.out.println("todas promociones :" + sql);
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Promociones> TodasPromociones(String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + " promociones.idpromociones,"
                + " promociones.idpromocion,"
                + " promocion.nombre,"
                + " promociones.tipo_valor,"
                + " promociones.valor_promocion,"
                + " promociones.fecha_inicial,"
                + " promociones.fecha_final ,"
                + " promociones.estado,"
                + " promociones.observacion,"
                + " promociones.cero,"
                + " promociones.uno,"
                + " promociones.dos,"
                + " promociones.tres,"
                + " promociones.cuatro,"
                + " promociones.cinco,"
                + " promociones.seis,"
                + " promociones.siete,"
                + " promociones.ocho,"
                + " promociones.nueve,"
                + " promociones.tipo_aplicadesde,"
                + " promociones.aplicadesde"
                + " FROM promociones  "
                + " join promocion on promociones.idpromocion = promocion.idpromocion"
                + " ORDER BY promociones." + attrOrder + " " + ascDesc;
        System.out.println("todas las promociones : " + sql);

        List<Promociones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {

            Promociones p = new Promociones(new Integer(o[0].toString()));
            p.setIdpromocion(new Promocion(new Integer(o[1].toString())));

            p.getIdpromocion().setNombre(o[2].toString());
            p.setTipoValor(o[3].toString());
            p.setValorPromocion(o[4].toString());

            p.setFechaInicial((Date) o[5]);
            p.setFechaFinal((Date) o[6]);
            p.setEstado(new Boolean(o[7].toString()));
            p.setObservacion(o[8].toString());
            p.setCero(new Boolean(o[9].toString()));
            p.setUno(new Boolean(o[10].toString()));
            p.setDos(new Boolean(o[11].toString()));
            p.setTres(new Boolean(o[12].toString()));
            p.setCuatro(new Boolean(o[13].toString()));
            p.setCinco(new Boolean(o[14].toString()));
            p.setSeis(new Boolean(o[15].toString()));
            p.setSiete(new Boolean(o[16].toString()));
            p.setOcho(new Boolean(o[17].toString()));
            p.setNueve(new Boolean(o[18].toString()));
            p.setTipoAplicadesde(o[19].toString());
            p.setAplicadesde(o[20].toString());

            lstR.add(p);

        }
        return lstR;
    }

    public List<Promociones> Promociones() {

        String sql = "SELECT "
                + "promociones.idpromocion,"
                + "promociones.idpromocion,"
                + " promocion.nombre,"
                + "promociones.tipo_valor,"
                + "promociones.valor_promocion,"
                + "promociones.fecha_inicial,"
                + "promociones.fecha_final ,"
                + "promociones.estado,"
                + "promociones.observacion,"
                + " promociones.cero,"
                + " promociones.uno,"
                + " promociones.dos,"
                + " promociones.tres,"
                + " promociones.cuatro,"
                + " promociones.cinco,"
                + " promociones.seis,"
                + " promociones.siete,"
                + " promociones.ocho,"
                + " promociones.nueve,"
                + " promociones.tipo_aplicadesde,"
                + " promociones.aplicadesde"
                + " FROM promociones  "
                + " join promocion on promociones.idpromocion = promocion.idpromocion";
        System.out.println("todas las promociones: " + sql);

        List<Promociones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Promociones p = new Promociones(new Integer(o[0].toString()));
            p.setIdpromocion(new Promocion(new Integer(o[1].toString())));

            p.getIdpromocion().setNombre(o[2].toString());
            p.setTipoValor(o[3].toString());
            p.setValorPromocion(o[4].toString());

            p.setFechaInicial((Date) o[5]);
            p.setFechaFinal((Date) o[6]);
            p.setEstado(new Boolean(o[7].toString()));
            p.setObservacion(o[8].toString());
            p.setCero(new Boolean(o[9].toString()));
            p.setUno(new Boolean(o[10].toString()));
            p.setDos(new Boolean(o[11].toString()));
            p.setTres(new Boolean(o[12].toString()));
            p.setCuatro(new Boolean(o[13].toString()));
            p.setCinco(new Boolean(o[14].toString()));
            p.setSeis(new Boolean(o[15].toString()));
            p.setSiete(new Boolean(o[16].toString()));
            p.setOcho(new Boolean(o[17].toString()));
            p.setNueve(new Boolean(o[18].toString()));
            p.setTipoAplicadesde(o[19].toString());
            p.setAplicadesde(o[20].toString());
            lstR.add(p);

        }
        return lstR;
    }

    public Promociones consultarFecha(String finicial, String ffinal, StringBuilder err) {

        String hql = "SELECT p "
                + "  FROM Promociones p "
                + " WHERE   p.fechaInicial ='" + finicial + "' and p.fechaFinal ='" + ffinal + "'";
        System.out.println("consulta fechas recarga " + hql);
        return objectFromHQL(hql);

    }

    public Promociones validaRangoFechas() {

        String hql = "SELECT p "
                + "  FROM Promociones p ";

        return objectFromHQL(hql);

    }

    public List<Promociones> ListarPromociones() {
        String sql = "SELECT "
                + " promociones.idpromociones, "
                + " promociones.idpromocion, "
                + " promociones.fecha_inicial,"
                + " promociones.fecha_final "
                + " from promociones"
                + " join promocion on promociones.idpromocion = promocion.idpromocion "
                + " where   promociones.fecha_inicial <= NOW() "
                + " and promociones.fecha_final >= NOW()  "
                + " AND promociones.estado= true "
                + " AND promocion.estado = true ";
        System.out.println("listado de validacion promociones " + sql);
        List<Promociones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);

        for (Object[] o : lst) {
            Promociones pr = new Promociones((Integer) o[0]);
            pr.setIdpromocion(new Promocion((Integer) o[1]));
            pr.setFechaInicial((Date) o[2]);
            pr.setFechaFinal((Date) o[3]);
            lstR.add(pr);

        }
        return lstR;
    }

    private boolean validaFechas(String finicial, String ffinal, StringBuilder err) {

        Promociones p = consultarFecha(finicial, ffinal, err);

        if (p != null) {
            err.append("las fechas ingresadas ya se encuentran registradas ");
            return false;
        }

        lstPromociones = ListarPromociones();

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

        Date fechaini = null;
        Date fechafinal = null;

        try {
            fechaini = formatter.parse(finicial);
            fechafinal = formatter.parse(ffinal);
        } catch (ParseException ex) {
            Logger.getLogger(PromocionesFacade.class.getName()).log(Level.SEVERE, null, ex);
        }

        for (Promociones vp : lstPromociones) {

            System.out.println("LISTADO DE PROMOCIONES INICIAL : " + vp.getFechaInicial());
            System.out.println("fecha inicial   : " + finicial);
            System.out.println("lLISTADO DE PROMOCIONES FINAL : " + vp.getFechaFinal());
            System.out.println("fecha final   : " + ffinal);

            if (fechaini.after(vp.getFechaInicial()) && fechafinal.before(vp.getFechaFinal())) {

                System.out.println("esta dentro del rango " + fechaini + " " + fechafinal);

                err.append("El rango de fechas ya fue registrado  " + fechaini + " " + fechafinal);
                return false;

            }

            if (fechaini.before(vp.getFechaInicial()) && fechafinal.after(vp.getFechaFinal())) {

                System.out.println("esta dentro del rango " + fechaini + " " + fechafinal);

                err.append("El rango de fechas ya fue registrado  " + fechaini + " " + fechafinal);
                return false;

            }

            if (fechaini.equals(vp.getFechaInicial()) && fechafinal.equals(vp.getFechaFinal())) {

                System.out.println("fecha inicial antes de 2 igual " + formatter.format(fechaini) + "" + vp.getFechaInicial());
                System.out.println("fecha final antes de 2 igual " + formatter.format(fechafinal) + "" + vp.getFechaFinal());

                System.out.println("no se puede ingresar esta dentro del rango");

                err.append("El rango de fechas ya fue registrado  ");
                return false;

            }
        }
        return true;
    }

    public void nuevapromo(String idpromocion, String tipopromo, String valorpromouno,
            String valorpromodos, String finicial, String ffinal, String estado,
            String observacion, String cedula, String cero, String uno, String dos,
            String tres, String cuatro, String cinco, String seis,
            String siete, String ocho, String nueve, String taplica, String caplicaa, String caplicab, String caplicac, String caplicad, StringBuilder err) {

        if (!validaFechas(finicial, ffinal, err)) {
            return;
        }

        System.out.println("datos promocion" + idpromocion + " " + tipopromo + " " + valorpromouno + " " + valorpromodos + " " + finicial + " " + ffinal + " " + estado + " " + observacion + " " + cedula
                + " " + caplicaa + " " + caplicab + " " + caplicac + " " + caplicad
        );
        beginTransaction();
        try {
            SessionImpl sess = getSess();
            String valpromo = "";
            String promocion = "";

            if (!valorpromouno.equals("0")) {

                promocion = "A";

            }

            if (!valorpromodos.equals("0")) {

                promocion = "B";
            }

            switch (promocion) {

                case "A":
                    valpromo = valorpromouno;
                    break; // break es opcional

                case "B":
                    valpromo = valorpromodos;
                    break; // break es opcional

            }

            String valcriterio = "";
            String criterio = "";

            if (!caplicaa.equals("no")) {

                criterio = "1";

            } else {
                valcriterio = "no";
            }

            if (!caplicab.equals("no")) {

                criterio = "2";

            } else {
                valcriterio = "no";
            }

            if (!caplicac.equals("no")) {

                criterio = "3";

            } else {
                valcriterio = "no";
            }

            if (!caplicad.equals("no")) {

                criterio = "4";

            } else {
                valcriterio = "no";
            }

            if (criterio.equals("1")) {
                valcriterio = caplicaa;
            }

            if (criterio.equals("2")) {
                valcriterio = caplicab;
            }

            if (criterio.equals("3")) {
                valcriterio = caplicac;
            }

            if (criterio.equals("4")) {
                valcriterio = caplicad;
            }

            if (taplica.equals("")) {
                taplica = "no";
            }

            System.out.println("valor promocional" + valpromo);

            String sql = "insert into promociones "
                    + "(idpromocion,tipo_valor,valor_promocion,fecha_inicial,"
                    + "fecha_final,estado,observacion,cero,uno,dos,tres,cuatro,cinco,seis,"
                    + "siete,ocho,nueve,tipo_aplicadesde,aplicadesde) "
                    + "values ('" + idpromocion + "','" + tipopromo + "',"
                    + "'" + valpromo + "','" + finicial + "',"
                    + "'" + ffinal + "','" + estado + "',"
                    + "'" + observacion + "',"
                    + "'" + cero + "',"
                    + "'" + uno + "',"
                    + "'" + dos + "',"
                    + "'" + tres + "',"
                    + "'" + cuatro + "',"
                    + "'" + cinco + "',"
                    + "'" + seis + "',"
                    + "'" + siete + "',"
                    + "'" + ocho + "',"
                    + "'" + nueve + "',"
                    + "'" + taplica + "',"
                    + "'" + valcriterio + "')";
            System.out.println("consulta insercion promo " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

    }

    public void actualizapromociones(String idpromocion, String tipopromo, String valorpromouno, String valorpromodos, String finicial, String ffinal, String estado, StringBuilder err) {

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String valpromo = "";
            String promocion = "";

            if (!valorpromouno.equals("0")) {

                promocion = "A";

            }

            if (!valorpromodos.equals("0")) {

                promocion = "B";
            }

            switch (promocion) {

                case "A":
                    valpromo = valorpromouno;
                    break; // break es opcional

                case "B":
                    valpromo = valorpromodos;
                    break; // break es opcional

            }

            Promociones ps = buscarpromocionesID(idpromocion, tipopromo, valpromo, finicial, ffinal);
            System.out.println("id promociones "
                    + ps.getIdpromociones());
            String sqld = " UPDATE promociones "
                    + " SET  estado          = 'false'"
                    + " WHERE idpromociones      != '" + ps.getIdpromociones() + "' ";

            System.out.println("update promociones: " + sqld);
            sess.createSQLQuery(sqld).executeUpdate();

            Promocion pr = promocionFacade.buscarpromocionbyid(idpromocion);

            String sqlf = " UPDATE promocion "
                    + " SET  estado  = '" + estado + "'"
                    + " WHERE idpromocion = '" + idpromocion + "'";
            sess.createSQLQuery(sqlf).executeUpdate();

            String sqlt = " UPDATE promocion "
                    + " SET  estado  = 'false'"
                    + " WHERE idpromocion <> '" + idpromocion + "'";
            sess.createSQLQuery(sqlt).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public void eactualizapromociones(String idpromocion, String tipopromo, String valorpromouno, String finicial, String ffinal, String estado, String promocion, StringBuilder err) {

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            Promociones ps = buscarpromocionesIDD(idpromocion, promocion, tipopromo, valorpromouno, finicial, ffinal);

            String sqld = " UPDATE promociones "
                    + " SET  estado          = 'false'"
                    + " WHERE idpromociones      != '" + idpromocion + "' ";

            System.out.println("update promociones: " + sqld);
            sess.createSQLQuery(sqld).executeUpdate();

            Promocion pr = promocionFacade.buscarpromocionbyid(promocion);

            String sqlf = " UPDATE promocion "
                    + " SET  estado  = '" + estado + "'"
                    + " WHERE idpromocion = '" + promocion + "'";
            sess.createSQLQuery(sqlf).executeUpdate();

            String sqlt = " UPDATE promocion "
                    + " SET  estado  = 'false'"
                    + " WHERE idpromocion <> '" + promocion + "'";
            sess.createSQLQuery(sqlt).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();
    }

    public void editarpromo(String nombre, String tipopromo, String valorpromouno,
            String finicial, String ffinal, String estado, String observacion,
            String cero, String uno, String dos, String tres, String cuatro,
            String cinco, String seis, String siete, String ocho, String nueve,
            String taplica, String caplicaa,
            String idpromocion, StringBuilder err) {

        Promociones pr = buscarIdpromociones(idpromocion);

        beginTransaction();
        try {
            SessionImpl sess = getSess();

            String sql = " UPDATE promociones "
                    + " SET tipo_valor  = '" + tipopromo + "',"
                    + " valor_promocion = '" + valorpromouno + "',"
                    + " fecha_inicial   = '" + finicial + "',"
                    + " fecha_final     = '" + ffinal + "',"
                    + " estado          = '" + estado + "',"
                    + " observacion     = '" + observacion + "',"
                    + " cero   = '" + cero + "', "
                    + " uno   = '" + uno + "', "
                    + " dos   = '" + dos + "' ,"
                    + " tres  = '" + tres + "', "
                    + " cuatro  = '" + cuatro + "', "
                    + " cinco   = '" + cinco + "', "
                    + " seis   = '" + seis + "' ,"
                    + " siete   = '" + siete + "', "
                    + " ocho   = '" + ocho + "', "
                    + " nueve   = '" + nueve + "', "
                    + " tipo_aplicadesde  = '" + taplica + "', "
                    + " aplicadesde  = '" + caplicaa + "' "
                    + " WHERE idpromociones      = '" + idpromocion + "' ";

            System.out.println("update promociones: " + sql);
            sess.createSQLQuery(sql).executeUpdate();

            commitTransaction();
        } catch (Exception e) {
            err.append(e.toString());
            e.printStackTrace();
            rollbackTransaction();
        }
        endTransaction();

    }

    public long countBuscar(String valbusq) {
        String sql = "SELECT COUNT(promociones.idpromociones)"
                + "  FROM promociones "
                + " join promocion on promociones.idpromocion = promocion.idpromocion"
                + "	WHERE to_tsvector(promocion.nombre"
                + ")@@to_tsquery('" + valbusq.replaceAll(" ", "&") + "') \n";
        return numFromSQL(sql, new BigInteger("0")).longValue();
    }

    public List<Promociones> buscarFullText(String valBusq, int first, int maxRegLista) {

        String sql = "SELECT "
                + " promociones.idpromociones,"
                + " promociones.idpromocion,"
                + " promocion.nombre,"
                + " promociones.tipo_valor,"
                + " promociones.valor_promocion,"
                + " promociones.fecha_inicial,"
                + " promociones.fecha_final ,"
                + " promociones.estado,"
                + " promociones.observacion,"
                + " promociones.cero,"
                + " promociones.uno,"
                + " promociones.dos,"
                + " promociones.tres,"
                + " promociones.cuatro,"
                + " promociones.cinco,"
                + " promociones.seis,"
                + " promociones.siete,"
                + " promociones.ocho,"
                + " promociones.nueve,"
                + " promociones.tipo_aplicadesde,"
                + " promociones.aplicadesde"
                + " FROM promociones  "
                + " join promocion on promociones.idpromocion = promocion.idpromocion"
                + "	WHERE to_tsvector(promocion.nombre \n"
                + " )@@to_tsquery('" + valBusq.replaceAll(" ", "&") + "') "
                + "ORDER BY promociones.idpromocion DESC";

        List<Promociones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Promociones p = new Promociones(new Integer(o[0].toString()));
            p.setIdpromocion(new Promocion(new Integer(o[1].toString())));

            p.getIdpromocion().setNombre(o[2].toString());
            p.setTipoValor(o[3].toString());
            p.setValorPromocion(o[4].toString());

            p.setFechaInicial((Date) o[5]);
            p.setFechaFinal((Date) o[6]);
            p.setEstado(new Boolean(o[7].toString()));
            p.setObservacion(o[8].toString());
            p.setCero(new Boolean(o[9].toString()));
            p.setUno(new Boolean(o[10].toString()));
            p.setDos(new Boolean(o[11].toString()));
            p.setTres(new Boolean(o[12].toString()));
            p.setCuatro(new Boolean(o[13].toString()));
            p.setCinco(new Boolean(o[14].toString()));
            p.setSeis(new Boolean(o[15].toString()));
            p.setSiete(new Boolean(o[16].toString()));
            p.setOcho(new Boolean(o[17].toString()));
            p.setNueve(new Boolean(o[18].toString()));
            p.setTipoAplicadesde(o[19].toString());
            p.setAplicadesde(o[20].toString());
            lstR.add(p);
        }

        return lstR;
    }

    public List<Promociones> listAllTipos(String attrOrder, String ascDesc) {
        String hql = "SELECT t "
                + " FROM Promociones t "
                + " ORDER BY " + attrOrder + " " + ascDesc;
        return findList(hql);
    }

    public Promociones NombrePromocion(String nombre) {
        String sql = "SELECT t "
                + " FROM Promociones t "
                + " join Promocion p on t.idpromocion = p.idpromocion"
                + " where p.nombre = '" + nombre + "' and t.estado = true";
        return objectFromSQL(sql);
    }

    @Override
    public void create(Promociones obj, StringBuilder err) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void edit(Promociones obj, StringBuilder err) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Promociones findpromocionById(Integer idpromocion) {
        String hql = "SELECT t "
                + " FROM Promociones t "
                + " where t.idpromociones = " + idpromocion + "";

        System.out.println("consulta promocion id " + hql);
        return objectFromHQL(hql);
    }

    public Promociones buscarIdpromociones(String idpromocion) {
        String hql = "SELECT t "
                + " FROM Promociones t "
                + " where t.idpromociones = '" + idpromocion + "'";

        System.out.println("consulta promocion id " + hql);
        return objectFromHQL(hql);
    }

    public Promociones ConteoPromocion() {

        String hql = "SELECT t "
                + "  FROM Promociones t "
                + " WHERE t.idpromocion.idpromocion = '1' "
                + " AND t.fechaInicial <= NOW()  "
                + " AND t.fechaFinal >= NOW()  "
                + "  AND t.idpromocion.estado = true  "
                + "  AND t.estado = true  ";
        System.out.println("busq idrecaudo " + hql);

        return objectFromHQL(hql);

    }

    public Promociones ConteoOtraPromocion() {

        String hql = "SELECT t "
                + "  FROM Promociones t "
                + " WHERE  "
                + "  t.fechaInicial <= NOW()  "
                + " AND t.fechaFinal >= NOW()  "
                + "  AND t.estado = true  ";
        System.out.println("todas otras promociones " + hql);

        return objectFromHQL(hql);

    }

    public Promociones ObtenerOtraPromocion() {

        String sql = "SELECT t "
                + " FROM promociones t "
                + " join  promocion p  on t.idpromocion = p.idpromocion"
                + " where  "
                + " t.fecha_inicial >= NOW()  AND"
                + " t.fecha_final >= NOW() "
                + " AND t.estado=true AND p.estado = true ";

        System.out.println("consulta otra promocion id: " + sql);
        return objectFromSQL(sql);

    }

    public double primerarecarga(String Reference1, String Reference3, double valor, StringBuilder err) {
        double total = 0;
        double porcentaje = 0;
        String error_mensaje = " ";
        String alert = "";
        String ffinal = "";
        String finicial = "";
        Boolean ValidaFechas = null;
        long id = Long.parseLong(Reference3);
        Benefactor b = benefactorFacade.findBenefactorByCedula(Reference3);

        if (b.getPrimerarecarga() == true) {

            System.out.println("Primera recarga entra");
            Promociones p = ConteoPromocion();

            if (p != null) {

                Promociones pr = ObtenerPromoClienteNuevo();

                System.out.println("fecha inicial recarga " + pr.getFechaInicial());
                String formato = "yyyy-MM-dd";
                DateTimeFormatter formateador = DateTimeFormatter.ofPattern(formato);
                LocalDateTime ahora = LocalDateTime.now();
                finicial = formateador.format(ahora);
                ffinal = formateador.format(ahora);

                ValidaFechas = validaFechasTransaccion(finicial, ffinal, err);

                if (ValidaFechas == true) {

                    calculopromocion(p, b, Reference1, valor);
                } else {
                    total = valor;
                }

            } else {
                total = valor;
            }

        } else {
            return total;
        }

        return total;
    }

    public double RealizaCalculoPromociones(Promociones p, Benefactor b, String Reference1, double valor) {
        double porcentaje = 0;
        double total = 0;

        if (p.getTipoValor().equals("Valor")) {
            total = valor + Double.parseDouble(p.getValorPromocion());
            System.out.println("suma total  " + total);

            recaudoFacade.ActualizaPromoRecaudo(Reference1, total, p.getIdpromociones(), p.getValorPromocion());
            benefactorFacade.actualizarbenefactor(b.getIdbenefactor());
        } else {

            porcentaje = valor * Double.parseDouble(p.getValorPromocion()) / 100;
            total = valor + porcentaje;
            System.out.println("suma total  " + total);
            recaudoFacade.ActualizaPromoRecaudo(Reference1, total, p.getIdpromociones(), p.getValorPromocion());
            benefactorFacade.actualizarbenefactor(b.getIdbenefactor());
        }

        return total;
    }

    public double calculopromocion(Promociones p, Benefactor b, String Reference1, double valor) {
        double porcentaje = 0;
        double total = 0;

        total = RealizaCalculoPromociones(p, b, Reference1, valor);
        return total;
    }

    public double otraspromociones(String Reference1, String Reference3, double valor, StringBuilder err) {
        double total = 0;
        double porcentaje = 0;
        String error_mensaje = " ";
        String alert = "";
        String ffinal_hoy = "";
        String finicial_hoy = "";
        Boolean ValidaFechas = null;
        long id = Long.parseLong(Reference3);

        Benefactor b = benefactorFacade.findBenefactorByCedula(Reference3);

        if (b.getPrimerarecarga() == false) {

            Promociones p = ConteoOtraPromocion();

            if (p != null) {

                System.out.println("fecha inicial recarga " + p.getFechaInicial());
                String formato = "yyyy-MM-dd";
                DateTimeFormatter formateador = DateTimeFormatter.ofPattern(formato);
                LocalDateTime ahora = LocalDateTime.now();
                ffinal_hoy = formateador.format(ahora);
                finicial_hoy = formateador.format(ahora);

                ValidaFechas = validaFechasTransaccion(finicial_hoy, ffinal_hoy, err);

                if (ValidaFechas == true) {
                    double total1 = CalculoClienteFrecuente(p, b, Reference1, valor);
                    double total2 = CalculoClienteMontoEspecial(p, b, Reference1, valor);
                    total = total1 + total2;

                } else {
                    total = valor;
                }

            } else {

                total = valor;
            }

        } else {
            total = valor;
        }

        return total;
    }

    public double CalculoClienteFrecuente(Promociones p, Benefactor b, String Reference1, double valor) {
        double total = 0;
        long vble2 = 0;
        long vble1 = 0;

//inicio promocion
        Recaudopromo rp = recaudopromoFacade.validarPromociones(p, b);
        if (rp == null) {
            vble2 = recaudoFacade.conteoRecaudos(b);

            vble1 = Integer.parseInt(p.getAplicadesde());
            System.out.println("conteo recaudos " + vble2 + " contidad minima " + vble1);
            System.out.println("tipo aplica desde " + p.getTipoAplicadesde());
            if (p.getTipoAplicadesde().equals("valor")) {
                System.out.println("es cliente frecuente ok" + vble1);
                if (vble2 >= vble1) {
                    System.out.println("es cliente frecuente" + vble2);
                    total = RealizaCalculoPromociones(p, b, Reference1, valor);
                }

            }

            //suma de recaudos 
            Double sumarec = recaudoFacade.SumaRecaudos(b);

            Double promoaplica = Double.valueOf(p.getAplicadesde());
            System.out.println("suma recaudos frecuente " + sumarec + " contidad minima frecuente " + promoaplica);
            if (p.getTipoAplicadesde().equals("pesos")) {
                System.out.println("es cliente frecuente ok" + sumarec);

                if (sumarec >= promoaplica) {
                    System.out.println("es cliente frecuente" + promoaplica);
                    total = RealizaCalculoPromociones(p, b, Reference1, valor);
                }

            }
        }
//promocion fin
        return total;
    }

    public double CalculoClienteMontoEspecial(Promociones p, Benefactor b, String Reference1, double valor) {
        double porcentaje = 0;
        double total = 0;

        Recaudopromo rp = recaudopromoFacade.validarPromociones(p, b);
        if (rp == null) {
            Double sumarec = recaudoFacade.SumaRecaudos(b);
            Double promoaplica = Double.valueOf(p.getAplicadesde());

            System.out.println("suma recaudos frecuente " + sumarec + " contidad minima frecuente " + promoaplica);
            if (p.getTipoAplicadesde().equals("pesos")) {
                System.out.println("monto especial " + sumarec);
                if (promoaplica >= valor) {
                    System.out.println("dato dado monto especial " + valor);
                    total = RealizaCalculoPromociones(p, b, Reference1, valor);
                }
            }
        }

        return total;
    }

    public double CalculoClientePicoyPlaca(Promociones p, Benefactor b, String Reference1, double valor) {
        double porcentaje = 0;
        double total = 0;

        Recaudopromo rp = recaudopromoFacade.validarPromociones(p, b);
        if (rp == null) {

        }

        return total;
    }

    public double CalculoClienteRecargaChoque(Promociones p, Benefactor b, String Reference1, double valor) {
        double porcentaje = 0;
        double total = 0;
        Recaudopromo rp = recaudopromoFacade.validarPromociones(p, b);
        if (rp == null) {

        }
        return total;
    }

    public double CalculoClienteCalendario(Promociones p, Benefactor b, String Reference1, double valor) {
        double porcentaje = 0;
        double total = 0;
        Recaudopromo rp = recaudopromoFacade.validarPromociones(p, b);
        if (rp == null) {

        }
        return total;
    }

    public List<Promociones> BuscarPromocionesById(String idpromocion, String attrOrder, String ascDesc) {

        String sql = "SELECT "
                + " promociones.idpromociones,"
                + " promociones.idpromocion,"
                + " promocion.nombre,"
                + " promociones.tipo_valor,"
                + " promociones.valor_promocion,"
                + " promociones.fecha_inicial,"
                + " promociones.fecha_final ,"
                + " promociones.estado,"
                + " promociones.observacion,"
                + " promociones.cero,"
                + " promociones.uno,"
                + " promociones.dos,"
                + " promociones.tres,"
                + " promociones.cuatro,"
                + " promociones.cinco,"
                + " promociones.seis,"
                + " promociones.siete,"
                + " promociones.ocho,"
                + " promociones.nueve,"
                + " promociones.tipo_aplicadesde,"
                + " promociones.aplicadesde"
                + " FROM promociones  "
                + " join promocion on promociones.idpromocion = promocion.idpromocion"
                + " where promociones.idpromociones = '" + idpromocion + "' "
                + " ORDER BY promociones." + attrOrder + " " + ascDesc;

        List<Promociones> lstR = new ArrayList<>();

        List<Object[]> lst = findNativeGeneric(sql);
        for (Object[] o : lst) {
            Promociones p = new Promociones(new Integer(o[0].toString()));
            p.setIdpromocion(new Promocion(new Integer(o[1].toString())));

            p.getIdpromocion().setNombre(o[2].toString());
            p.setTipoValor(o[3].toString());
            p.setValorPromocion(o[4].toString());

            p.setFechaInicial((Date) o[5]);
            p.setFechaFinal((Date) o[6]);
            p.setEstado(new Boolean(o[7].toString()));
            p.setObservacion(o[8].toString());
            p.setCero(new Boolean(o[9].toString()));
            p.setUno(new Boolean(o[10].toString()));
            p.setDos(new Boolean(o[11].toString()));
            p.setTres(new Boolean(o[12].toString()));
            p.setCuatro(new Boolean(o[13].toString()));
            p.setCinco(new Boolean(o[14].toString()));
            p.setSeis(new Boolean(o[15].toString()));
            p.setSiete(new Boolean(o[16].toString()));
            p.setOcho(new Boolean(o[17].toString()));
            p.setNueve(new Boolean(o[18].toString()));
            p.setTipoAplicadesde(o[19].toString());
            p.setAplicadesde(o[20].toString());
            lstR.add(p);
        }

        return lstR;

    }

    public Promociones buscarpromocionesID(String idpromocion, String tipopromo, String valpromo, String finicial, String ffinal) {
        String hql = "SELECT p "
                + "  FROM Promociones p "
                + " WHERE  p.idpromocion ='" + idpromocion + "' and      p.tipoValor ='" + tipopromo + "'"
                + "and      p.valorPromocion ='" + valpromo + "' and"
                + "  p.fechaInicial ='" + finicial + "' and p.fechaFinal ='" + ffinal + "'";
        System.out.println(" promociones id" + hql);
        return objectFromHQL(hql);

    }

    public Promociones buscarpromocionesIDD(String idpromocion, String promocion, String tipopromo, String valpromo, String finicial, String ffinal) {
        String hql = "SELECT p "
                + "  FROM Promociones p "
                + " WHERE  p.idpromociones ='" + promocion + "' and      p.tipoValor ='" + tipopromo + "'"
                + "and      p.valorPromocion ='" + valpromo + "' and"
                + "  p.fechaInicial ='" + finicial + "' and p.fechaFinal ='" + ffinal + "'";
        System.out.println(" promociones id" + hql);
        return objectFromHQL(hql);

    }

    private Boolean validaFechasTransaccion(String finicial, String ffinal, StringBuilder err) {

        Boolean vfecha = null;
        lstPromociones = ListarPromociones();

        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

        Date fechaini = null;
        Date fechafinal = null;

        try {
            fechaini = formatter.parse(finicial);
            fechafinal = formatter.parse(ffinal);
        } catch (ParseException ex) {
            Logger.getLogger(PromocionesFacade.class.getName()).log(Level.SEVERE, null, ex);
        }

        for (Promociones vp : lstPromociones) {

            System.out.println("LISTADO DE PROMOCIONES INICIAL : " + vp.getFechaInicial());
            System.out.println("fecha inicial   : " + finicial);
            System.out.println("lLISTADO DE PROMOCIONES FINAL : " + vp.getFechaFinal());
            System.out.println("fecha final   : " + ffinal);

            if (fechaini.after(vp.getFechaInicial()) && fechafinal.before(vp.getFechaFinal())) {

                System.out.println("esta dentro del rango " + fechaini + " " + fechafinal);

                return vfecha = true;

            }

            if (fechaini.before(vp.getFechaInicial()) && fechafinal.after(vp.getFechaFinal())) {

                System.out.println("esta dentro del rango " + fechaini + " " + fechafinal);

                return vfecha = true;

            }

            if (fechaini.equals(vp.getFechaInicial()) && fechafinal.equals(vp.getFechaFinal())) {

                System.out.println("fecha inicial antes de 2 igual " + formatter.format(fechaini) + "" + vp.getFechaInicial());
                System.out.println("fecha final antes de 2 igual " + formatter.format(fechafinal) + "" + vp.getFechaFinal());

                return vfecha = true;

            }
        }
        return vfecha = false;
    }

    public Promociones ObtenerPromoClienteNuevo() {
        String hql = "SELECT t "
                + "  FROM Promociones t "
                + " WHERE t.idpromocion.idpromocion = '1' "
                + " AND t.fechaInicial <= NOW()  "
                + " AND t.fechaFinal >= NOW()  "
                + "  AND t.idpromocion.estado = true  "
                + "  AND t.estado = true  ";
        System.out.println("Obtener Promocion Cliente " + hql);
        return objectFromHQL(hql);

    }

}
