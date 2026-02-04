/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Configuracion;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface ConfiguracionInterface {
    
	List<Configuracion> devolveDatoById(int id)  throws Exception;

	Configuracion buscarDatoPorDato(Configuracion datos)  throws Exception;
	 
	String agregarDato(Configuracion datos)  throws Exception;

	String actualizarDato(Configuracion datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
