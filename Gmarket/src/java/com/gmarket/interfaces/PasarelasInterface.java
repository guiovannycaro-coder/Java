/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Pasarelas;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface PasarelasInterface {
           List<Pasarelas> devolveDatoById(int id)  throws Exception;

	Pasarelas buscarDatoPorDato(Pasarelas datos)  throws Exception;
	 
	String agregarDato(Pasarelas datos)  throws Exception;

	String actualizarDato(Pasarelas datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
