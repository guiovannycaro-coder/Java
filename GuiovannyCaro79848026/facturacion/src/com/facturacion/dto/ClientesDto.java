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
import com.facturacion.pojo.Clientes;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class ClientesDto {
    
    Conexion cnn = new Conexion();
    Connection con;
    PreparedStatement st;
    ResultSet rs;
    
    
    public List consListClientes(String sql) {
        ArrayList<Clientes> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Clientes clie = new Clientes();
                      clie.setId(rs.getInt("id"));
    clie.setIdcliente(rs.getString("idcliente"));
    clie.setIdtipo(rs.getInt("idtipo"));
    clie.setNombres(rs.getString("nombres"));
    clie.setApellidos(rs.getString("apellidos"));
    clie.setDireccion(rs.getString("direccion"));
    clie.setTelefono(rs.getString("telefono"));
    clie.setIdciudad(rs.getInt("idciudad"));
    clie.setFechanacimiento(rs.getDate("fechanacimiento"));
    clie.setFechaingreso(rs.getDate("fechaingreso"));
    
       
                
                list.add(clie);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

    public String crearCliente(String sql) {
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
    
     public String editarCliente(String sql) {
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
     
     
     public  int  consByIdcliente(String sql){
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
     
      public String eliminarCliente(String sql) {
        String mensaje = "";
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            st.executeUpdate();
           st.close();
            con.close();
            
             mensaje = "El registro  ha sido eliminado";
             System.out.println("eliminar registro " + mensaje);
        } catch (Exception e) {
            
            mensaje = "El registro no ha sido eliminado";
        }
        return mensaje;
    }
      
          public List consListClienteById(String sql) {
        ArrayList<Clientes> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                   Clientes clie = new Clientes();
                clie.setId(rs.getInt("id"));    
    clie.setIdcliente(rs.getString("idcliente"));
    clie.setIdtipo(rs.getInt("idtipo"));
    clie.setNombres(rs.getString("nombres"));
    clie.setApellidos(rs.getString("apellidos"));
    clie.setDireccion(rs.getString("idireccion"));
    clie.setTelefono(rs.getString("telefono"));
    clie.setIdciudad(rs.getInt("idciudad"));
    clie.setFechanacimiento(rs.getDate("fechanacimiento"));
    clie.setFechaingreso(rs.getDate("fechaingreso"));
                
                list.add(clie);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }
          
          public  int     consIdClientes(String sql){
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
