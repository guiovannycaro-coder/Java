/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Persona;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface PersonaInterface {
      List<Persona> devolveDatoById(int id)  throws Exception;

	Persona buscarDatoPorDato(Persona datos)  throws Exception;
	 
	String agregarDato(Persona datos)  throws Exception;

	String actualizarDato(Persona datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
