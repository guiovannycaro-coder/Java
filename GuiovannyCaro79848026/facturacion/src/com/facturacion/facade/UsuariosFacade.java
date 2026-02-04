/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.facade;



import com.facturacion.dto.UsuariosDto;
import com.facturacion.interfases.UsuariosInt;
import com.facturacion.pojo.Usuarios;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Lenovo
 */
public class UsuariosFacade implements UsuariosInt {

    
     public boolean existeusuario(String usuario){
         UsuariosDto prod = new UsuariosDto();
    String sql = "select (1) from usuarios usuarios where idusuario = '" + usuario + "'";
       return  prod.existeusuario(sql);
    }
     
    public ResultSet getUsuarios(){
         UsuariosDto prod = new UsuariosDto();
     String sql = "select * from usuarios";
       return  prod.getUsuarios(sql);
    }
    
      public int numerousuarios(){
         UsuariosDto prod = new UsuariosDto();
           String sql = "select count(*) as num from usuarios";
            return  prod.numerousuarios(sql);
    }
    
    public boolean validaUsuario(String usuario,String clave){
         UsuariosDto prod = new UsuariosDto();
            String sql = "select (1) from usuarios usuarios where idusuario = '" + usuario + "'"
                    + " and contrasena ='" + clave + "'";
            System.out.println("usuario" + sql);
            return  prod.consValidUsuarios(sql);
    }
    
     public int getPerfil(String usuario) {
            UsuariosDto prod = new UsuariosDto();
            String sql = "select perfil from usuarios usuarios where idusuario = '" + usuario + "'";

        
              return  prod.consPerfilUsuarios(sql);
        
    }
    
        @Override
     public List<Usuarios> listUsuarios()
        {
        
          UsuariosDto prod = new UsuariosDto();
            ArrayList<Usuarios> list = new ArrayList<>();
                String sql = "select * from usuarios "
                + " ORDER BY idusuario ASC ";
                     return   prod.consListUsuarios(sql);
  
    }
    
    @Override
    public String CrearUsuarios(Usuarios obj) {
    UsuariosDto prod = new UsuariosDto();
      String alert = "";
        String sql = "INSERT INTO  usuarios "
                + " (idusuario  ,"
                + " nombre ,"
                + "apellido,"
                + "perfil,"
                + "contrasena  ) values "
                + " ( '" + obj.getIdusuario()+ "'  ,"
               +  " '" + obj.getNombre()+ " ',"
                + " '" + obj.getApellido()+ "'  ,"
                + " '" + obj.getPerfil()+ " ' ,"
                + " '" + obj.getContrasena()+ "'  "
                + "  ) ; ";
    
        alert = prod.crearUsuario(sql);

        return alert;

     
    }

    @Override
    public List<Usuarios> listByIdUsuarios(Integer idusuario) {
        
          UsuariosDto prod = new UsuariosDto();
            ArrayList<Usuarios> list = new ArrayList<>();
                String sql = "select * from usuarios "
                + " WHERE "
                + " idusuario = " + idusuario+ " ORDER BY idusuario ASC ";
                     return   prod.consListUsuarios(sql);
  
    }

    @Override
    public String  editUsuario(Usuarios obj) {
     UsuariosDto prod = new UsuariosDto();
      String alert = "";
        String sql = "UPDATE usuarios SET "
                + " nombre  = '" + obj.getNombre()+ " ',"
                + " apellido = '" + obj.getApellido()+ "' ,"
                + " perfil = '" + obj.getPerfil()+ "', "
                  + " contrasena = '" + obj.getContrasena()+ "' "
                + " WHERE "
                + " idusuario  = '" +obj.getIdusuario()+ "'";
        System.out.println("cons " + sql);
        alert = prod.editarUsuario(sql);

        return alert;
    }
    
    
   public String   CambioclaveUsuarios(String usuario,String  clave){
    UsuariosDto prod = new UsuariosDto();
      String alert = "";
        String sql = "UPDATE usuarios SET "
                  + " contrasena = '" + clave+ "' "
                + " WHERE "
                + " idusuario  = '" +usuario+ "'";
        System.out.println("cons " + sql);
        alert = prod.CambioclaveUsuario(sql);
        
        return alert;
    }

    @Override
    public String deleteUsuario(String usuario ) {
        UsuariosDto prod = new UsuariosDto();
      String alert = "";
        String sql = "delete  from usuarios "
                + " WHERE "
                + " idusuario =  '" + usuario + "' ";
        System.out.println("consulta" + sql);
        alert = prod.EliminarUsuario(sql);

        return alert;
    }

    @Override
    public  List<Usuarios> findByNomUsuario(String nombre) {
        UsuariosDto prod = new UsuariosDto();
                String sql = "select * from usuarios "
                + " WHERE "
                + " nombre = " +nombre+ " ";
                
                return   prod.consListUsuarios(sql);
    }




}
