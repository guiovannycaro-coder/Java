/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Recaudopromo;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface RecaudoPromoInterface {
        List<Recaudopromo> devolveDatoById(int id)  throws Exception;

	Recaudopromo buscarDatoPorDato(Recaudopromo datos)  throws Exception;
	 
	String agregarDato(Recaudopromo datos)  throws Exception;

	String actualizarDato(Recaudopromo datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
