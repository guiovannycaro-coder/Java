/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Recaudo;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface RecaudoInterface {
     List<Recaudo> devolveDatoById(int id)  throws Exception;

	Recaudo buscarDatoPorDato(Recaudo datos)  throws Exception;
	 
	String agregarDato(Recaudo datos)  throws Exception;

	String actualizarDato(Recaudo datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
