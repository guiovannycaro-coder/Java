/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.facade.entity;

import com.tncity.facade.general.AbstractFacade;
import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Promocion;
import com.tncity.jpa.pojo.Promociones;

import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Recaudopromo;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.PersistenceUnit;
import java.util.List;
@Stateless
public class RecaudopromoFacade extends AbstractFacade<Recaudopromo> {

    @PersistenceUnit
    private EntityManagerFactory emf;

    @Override
    protected EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public RecaudopromoFacade() {
        super(Recaudopromo.class);
    }

    @Override
    protected String[] attrsQueryLight() {
        String[] attrs = {"idrecpromocion","idpromocion", "idrecaudo"};
        return attrs;
    }

    @Override
    protected String[] attrFullTextCriteria() {
        String[] attrs = {"nombre"};
        return attrs;
    }

    @Override
    protected Recaudopromo parseObject(Object[] o) {
        Recaudopromo b = new Recaudopromo((Integer) o[0]);
        b.setIdrecaudo(new Recaudo(new Long(o[1].toString())));
        b.setIdpromociones(new Promociones( new Integer(o[2].toString())));
       
        return b;
    }

    @Override
    public void create(Recaudopromo obj, StringBuilder err) {
        createGeneral(obj, err);
    }

    @Override
    public void edit(Recaudopromo obj, StringBuilder err) {
        editGeneral(obj, err);
    }

    @Override
    public void delete(Object idbarrio, StringBuilder err) {
        deleteGeneral(idbarrio, err);
    }
    
    
    
    public Recaudopromo validapromocion(Long b,String idpromocion) {
        Recaudopromo r = null;
        String sql = "select * from "
                + " recaudopromo "
                + " join recaudo on recaudopromo.idrecaudo = recaudo.idrecaudo "
                + "join promociones on recaudopromo.idpromocion = promociones.idpromocion "
                + " join benefactor on recaudo.idbenefactor = benefactor.idbenefactor "
                + " where benefactor.idbenefactor = '"+ b +"' and promociones.idpromocion = '"+idpromocion+"'";
        System.out.println("consulta valida promociones " + sql);
         return objectFromSQL(sql);
    }
    
    public Recaudopromo validarPromociones(Promociones p,Benefactor b){
    
         String sql = " select * from "
                + " recaudopromo "
                + " join recaudo on recaudopromo.idrecaudo = recaudo.idrecaudo "
                + " join promociones on recaudopromo.idpromocion = promociones.idpromociones "
                + " where  recaudo.created_at > current_date - interval '1' MONTH "
                + " and recaudo.idbenefactor = '"+ b.getIdbenefactor()+"' "
                + " and promociones.idpromociones = '"+p.getIdpromociones()+"'";
        System.out.println("consulta valida promociones " + sql);
          return objectFromSQL(sql); 
    }
    

}
