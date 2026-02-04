/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Ciudad;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface CiudadInterface {
       List<Ciudad> devolverListaDatos() throws Exception;

	List<Ciudad> devolveDatoById(int id)  throws Exception;

	Ciudad buscarDatoPorDato(Ciudad datos)  throws Exception;
	 
	String agregarDato(Ciudad clientes)  throws Exception;

	String actualizarDato(Ciudad clientes)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
