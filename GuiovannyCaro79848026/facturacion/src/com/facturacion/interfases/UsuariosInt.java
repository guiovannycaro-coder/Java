/*
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.interfases;


import com.facturacion.pojo.Usuarios;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface UsuariosInt {
    
        public String CrearUsuarios(Usuarios obj);
        
       public List<Usuarios> listUsuarios();
       
    public List<Usuarios> listByIdUsuarios(Integer idcliente);

    public String editUsuario(Usuarios obj);

    public String deleteUsuario(String cliente);

    public List<Usuarios>  findByNomUsuario(String nombre);
}
