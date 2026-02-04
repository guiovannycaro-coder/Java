/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.dao;

import com.gmarket.util.executeQueryBD;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Lenovo
 */
public class validacionIngresoDao {
        executeQueryBD query = new executeQueryBD();
   
    ResultSet resulSelect;
    int r=0;
    public boolean validarUsuario(String usuario,String clave){
         System.out.println("usuario " + usuario);
           System.out.println("clave " + clave);
            try {
               String sql ="select (1) from usuario where username='"+usuario+"' and contrasena='"+clave+"' and is_activo = 'TRUE'";
                System.out.println("consulta " + sql);
               resulSelect = query.executeSelectBd(sql);
                if(resulSelect.next()) return true;
                else return false;
            } catch (SQLException ex) {
                Logger.getLogger(validacionIngresoDao.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
    
    }
    
    
        public boolean validarCliente(String usuario,String clave){
      
            try {
               String sql ="select (1) from cliente where email='"+usuario+"' and password='"+clave+"' and is_activo = 'TRUE'";
                resulSelect = query.executeSelectBd(sql);
                if(resulSelect.next()) return true;
                else return false;
            } catch (SQLException ex) {
                Logger.getLogger(validacionIngresoDao.class.getName()).log(Level.SEVERE, null, ex);
                return false;
            }
    
    }
    
    
    
    
}
