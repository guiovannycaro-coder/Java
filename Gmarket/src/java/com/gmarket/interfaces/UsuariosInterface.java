/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Usuario;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface UsuariosInterface {
     List<Usuario> devolveDatoById(int id)  throws Exception;

	Usuario buscarDatoPorDato(Usuario datos)  throws Exception;
	 
	String agregarDato(Usuario datos)  throws Exception;

	String actualizarDato(Usuario datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
