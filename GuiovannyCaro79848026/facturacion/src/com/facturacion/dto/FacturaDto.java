/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.dto;

/**
 *
 * @author Lenovo
 */
import com.facturacion.Util.Utilidades;
import com.facturacion.config.Conexion;
import com.facturacion.pojo.Factura;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class FacturaDto {
    
    Conexion cnn = new Conexion();
    Connection con;
    PreparedStatement st;
    ResultSet rs;
    
    
    public List consListFactura(String sql) {
        ArrayList<Factura> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Factura est = new Factura();
                est.setIdfactura(rs.getInt("idfactura"));
                est.setCliente(rs.getInt("cliente"));
                est.setFecha(Utilidades .stringtodate(rs.getString("fecha")));
                est.setObservacion("observacion");
                est.setDireccionenvio(rs.getString("direccionenvio"));
                est.setTelefono(rs.getString("telefono"));
               
                
                list.add(est);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

    
       
        
    public String CrearFactura(String sql) {
        String mensaje = "";
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            st.executeUpdate();
           st.close();
            con.close();
            
             mensaje = "El registro  ha sido ingresado";
        } catch (Exception e) {
            
            mensaje = "El registro no ha sido ingresado";
        }
        return mensaje;
    }
    
     public String Editar(String sql) {
        String mensaje = "";
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            st.executeUpdate();
           st.close();
            con.close();
            
             mensaje = "El registro  ha sido editado";
        } catch (Exception e) {
            
            mensaje = "El registro no ha sido editado";
        }
        return mensaje;
    }
     
      public String Eliminar(String sql) {
        String mensaje = "";
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            st.executeUpdate();
           st.close();
            con.close();
            
             mensaje = "El registro  ha sido eliminado";
        } catch (Exception e) {
            
            mensaje = "El registro no ha sido eliminado";
        }
        return mensaje;
    }
      
          public List consListFacturaById(String sql) {
        ArrayList<Factura> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Factura est = new Factura();
                est.setIdfactura(rs.getInt("idfactura"));
                est.setCliente(rs.getInt("cliente"));
                est.setFecha(Utilidades .stringtodate(rs.getString("fecha")));
                est.setObservacion("observacion");
                est.setDireccionenvio(rs.getString("direccionenvio"));
                est.setTelefono(rs.getString("telefono"));
                
                list.add(est);
                
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }
          
         public  int  consIdFactura(String sql){
          
            try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
             rs =   st.executeQuery();
            if (rs.next()) {
                return rs.getInt("idfactura");
            } else {
                return 0;
            }
        } catch (Exception e) {
            System.out.println("Error sql " + e);
            return 0;
        }
          }

}
