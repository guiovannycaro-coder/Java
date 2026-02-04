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
import com.facturacion.config.Conexion;
import com.facturacion.pojo.detalleFactura;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class detalleFacturaDto {
    
    Conexion cnn = new Conexion();
    Connection con;
    PreparedStatement st;
    ResultSet rs;
    
    
    public List consListDetalleFactura(String sql) {
        ArrayList<detalleFactura> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                detalleFactura est = new detalleFactura();
                est.setIdfactura(rs.getInt("idfactura"));
                est.setCliente(rs.getInt("cliente"));
                est.setFecha(rs.getString("fecha"));
                String s=rs.getString("dato");  
              char c=  s.charAt(0);
                est.setDato(c);
                est.setDato1(rs.getString("dato1"));
                est.setDato2(rs.getString("dato2"));
                est.setDato3(rs.getString("dato3"));
               est.setDato4(rs.getString("dato4"));
               est.setDato5(rs.getString("dato5"));
                
                list.add(est);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

    
       
        
    public String crearDetalleFactura(String sql) {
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
    
     public String editarDetalle(String sql) {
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
     
      public String eliminarDetalle(String sql) {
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
      
          public List consListProductoById(String sql) {
        ArrayList<detalleFactura> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                detalleFactura est = new detalleFactura();
                 est.setIdfactura(rs.getInt("idfactura"));
                est.setCliente(rs.getInt("cliente"));
                est.setFecha(rs.getString("fecha"));
                  String s=rs.getString("dato");  
              char c=  s.charAt(0);
                est.setDato(c);
                est.setDato1(rs.getString("dato1"));
                est.setDato2(rs.getString("dato2"));
                est.setDato3(rs.getString("dato3"));
               est.setDato4(rs.getString("dato4"));
               est.setDato5(rs.getString("dato5"));
                list.add(est);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

}
