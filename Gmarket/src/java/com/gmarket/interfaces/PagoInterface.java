/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Pago;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface PagoInterface {
        List<Pago> devolveDatoById(int id)  throws Exception;

	Pago buscarDatoPorDato(Pago datos)  throws Exception;
	 
	String agregarDato(Pago datos)  throws Exception;

	String actualizarDato(Pago datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
