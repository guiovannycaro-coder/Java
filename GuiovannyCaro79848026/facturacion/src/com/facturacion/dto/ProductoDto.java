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
import com.facturacion.pojo.Productos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class ProductoDto {
    
    Conexion cnn = new Conexion();
    Connection con;
    PreparedStatement st;
    ResultSet rs;
    
    
    public List consListProductos(String sql) {
        ArrayList<Productos> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Productos est = new Productos();
                    est.setId(rs.getInt("id"));
                est.setIdproducto(rs.getString("idproducto"));
                est.setDescripcion(rs.getString("descripcion"));
                est.setIva(rs.getInt("iva"));
                est.setPrecio(rs.getInt("precio"));
                est.setNota(rs.getString("nota"));
                  est.setCantidad(Integer.parseInt(rs.getString("cantidad")));
                list.add(est);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

    
        public  Productos consPosProductos(String sql) {
       Productos est = new Productos();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                est.setId(rs.getInt("id"));
                est.setIdproducto(rs.getString("idproducto"));
                est.setDescripcion(rs.getString("descripcion"));
                est.setIva(rs.getInt("iva"));
                est.setPrecio(rs.getInt("precio"));
                est.setNota(rs.getString("nota"));
                    est.setCantidad(Integer.parseInt(rs.getString("cantidad")));
             
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return est;

    }
        
    public String Crear(String sql) {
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
      
          public List consListProductoById(String sql) {
        ArrayList<Productos> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Productos est = new Productos();
                      est.setId(rs.getInt("id"));
                est.setIdproducto(rs.getString("idproducto"));
                est.setDescripcion(rs.getString("descripcion"));
                est.setIva(rs.getInt("iva"));
                est.setPrecio(rs.getInt("precio"));
                est.setNota(rs.getString("nota"));
                est.setCantidad(Integer.parseInt(rs.getString("cantidad")));
                list.add(est);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }
          

    public  int     consIdProducto(String sql){
               try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
             rs =   st.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                return 0;
            }
        } catch (Exception e) {
            System.out.println("Error sql " + e);
            return 0;
        }
          }
    

               public  int     consByIdproducto(String sql){
               try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
             rs =   st.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            } else {
                return 0;
            }
        } catch (Exception e) {
            System.out.println("Error sql " + e);
            return 0;
        }
          }  
}
