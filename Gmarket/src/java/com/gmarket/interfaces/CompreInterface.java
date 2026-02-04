/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Compra;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface CompreInterface {
    
	List<Compra> devolveDatoById(int id)  throws Exception;

	Compra buscarDatoPorDato(Compra datos)  throws Exception;
	 
	String agregarDato(Compra datos)  throws Exception;

	String actualizarDato(Compra datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
