/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Transacciones;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface TransaccionInterface {
     List<Transacciones> devolveDatoById(int id)  throws Exception;

	Transacciones buscarDatoPorDato(Transacciones datos)  throws Exception;
	 
	String agregarDato(Transacciones datos)  throws Exception;

	String actualizarDato(Transacciones datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
