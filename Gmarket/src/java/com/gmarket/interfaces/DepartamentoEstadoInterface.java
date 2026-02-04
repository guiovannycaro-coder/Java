/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Departamentoestado;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface DepartamentoEstadoInterface {
   
        List<Departamentoestado> devolveDatoById(int id)  throws Exception;

	Departamentoestado buscarDatoPorDato(Departamentoestado datos)  throws Exception;
	 
	String agregarDato(Departamentoestado datos)  throws Exception;

	String actualizarDato(Departamentoestado datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
