package com.gmarket.dao;


import com.gmarket.util.executeQueryBD;

import java.sql.ResultSet;
import com.gmarket.models.Cliente;

public class ClienteDAO {

   executeQueryBD query = new executeQueryBD();
   

      ResultSet resulSelect;

    public Cliente Validar(String email, String pass) {
        
        
        String sql="select * from cliente where Email='"+email+"' and Password='"+pass+"'";
        Cliente c=new Cliente();
        try {
              resulSelect = query.executeSelectBd(sql);
              
            while (resulSelect.next()) {
                c.setId(resulSelect.getInt(1));
                c.setDni(resulSelect.getString(2));
                c.setNombres(resulSelect.getString(3));
                c.setDireccion(resulSelect.getString(4));
                c.setEmail(resulSelect.getString(5));
                c.setPass(resulSelect.getString(6));
            }
        } catch (Exception e) {
        }
        return c;        
    }
    public int AgregarCliente(Cliente c) {
        String sql="INSERT INTO cliente (Dni, Nombres, Direccion, Email, Password)"
                + "values"
                + "("+c.getDni()+",'"+c.getNombres()+"','"+c.getDireccion()+"','"+c.getEmail()+"','"+c.getPass()+"')";        
        try {
         
           boolean rpt = query.executeUpdateBd(sql);
        } catch (Exception e) {
        }
        return 1;        
    }
}
