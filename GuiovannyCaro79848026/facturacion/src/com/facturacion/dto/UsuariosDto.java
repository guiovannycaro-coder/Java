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
import com.facturacion.pojo.Usuarios;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuariosDto {
    
    Conexion cnn = new Conexion();
    Connection con;
    PreparedStatement st;
    ResultSet rs;
    
    
        public boolean existeusuario(String sql) {

        try {
           

           con = cnn.getConnection();
             st = con.prepareStatement(sql);
             rs = st.executeQuery();
            if (rs.next()) {

                return true;
            } else {
                return false;

            }
        } catch (SQLException ex) {
            Logger.getLogger(UsuariosDto.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }
        
    
       public ResultSet getUsuarios(String sql) {

        try {
             con = cnn.getConnection();
             st = con.prepareStatement(sql);
            return   rs = st.executeQuery();
        } catch (SQLException ex) {
            Logger.getLogger(UsuariosDto.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }
    
    public int numerousuarios(String sql) {
        try {

            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("num");
            } else {
                return 0;
            }

        } catch (SQLException ex) {
            Logger.getLogger(UsuariosDto.class.getName()).log(Level.SEVERE, null, ex);
            return 0;
        }

    }
    
  public int  consPerfilUsuarios(String sql){
    try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            
            if (rs.next()) {

                return rs.getInt("perfil");
            } else {
                return -1;

            }
             
        } catch (Exception ex) {
           Logger.getLogger(UsuariosDto.class.getName()).log(Level.SEVERE, null, ex);
            return -1;
        }
  }
    
      public boolean consValidUsuarios(String sql) {
            try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            
             if (rs.next()) {

                return true;
            } else {

                return false;
            }
             
        } catch (Exception ex) {
           Logger.getLogger(UsuariosDto.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
            
      }
    
    
    public List consListUsuarios(String sql) {
        ArrayList<Usuarios> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                Usuarios usu = new Usuarios();
                       usu.setId(rs.getInt("id"));
                    usu.setIdusuario(rs.getString("idusuario"));
     usu.setNombre(rs.getString("nombre"));
     usu.setApellido(rs.getString("apellido"));
     usu.setPerfil(rs.getInt("perfil"));
     usu.setContrasena(rs.getString("contrasena"));

                list.add(usu);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

    public String crearUsuario(String sql) {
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
    
     public String editarUsuario(String sql) {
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
     
     
     public String CambioclaveUsuario(String sql) {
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
     
      public String EliminarUsuario(String sql) {
        String mensaje = "";
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            st.executeUpdate();
           st.close();
            con.close();
            
             mensaje = "El registro  ha sido Eliminado";
        } catch (Exception e) {
            
            mensaje = "El registro no ha sido Eliminado";
        }
        return mensaje;
    }
      
          public List consListUsuarioById(String sql) {
        ArrayList<Usuarios> list = new ArrayList<>();
        try {
            con = cnn.getConnection();
            st = con.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                            Usuarios usu = new Usuarios();
                    usu.setId(rs.getInt("id"));
                    usu.setIdusuario(rs.getString("idusuario"));
     usu.setNombre(rs.getString("nombre"));
     usu.setApellido(rs.getString("apellido"));
     usu.setPerfil(rs.getInt("perfil"));
     usu.setContrasena(rs.getString("contrasena"));
                
                list.add(usu);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return list;

    }

}
