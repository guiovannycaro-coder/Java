/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Parametrossms;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface ParametrossmsInterface {
                List<Parametrossms> devolveDatoById(int id)  throws Exception;

	Parametrossms buscarDatoPorDato(Parametrossms datos)  throws Exception;
	 
	String agregarDato(Parametrossms datos)  throws Exception;

	String actualizarDato(Parametrossms datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
