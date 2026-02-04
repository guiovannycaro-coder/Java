/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Perfil;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface PerfilInterface {
          List<Perfil> devolveDatoById(int id)  throws Exception;

	Perfil buscarDatoPorDato(Perfil datos)  throws Exception;
	 
	String agregarDato(Perfil datos)  throws Exception;

	String actualizarDato(Perfil datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
