/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Pasarelapago;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface PasarelasPagoInterface {
      List<Pasarelapago> devolveDatoById(int id)  throws Exception;

	Pasarelapago buscarDatoPorDato(Pasarelapago datos)  throws Exception;
	 
	String agregarDato(Pasarelapago datos)  throws Exception;

	String actualizarDato(Pasarelapago datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
