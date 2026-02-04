/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Cuentamovimiento;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface CuentaMovimientoInterface {
    	List<Cuentamovimiento> devolveDatoById(int id)  throws Exception;

	Cuentamovimiento buscarDatoPorDato(Cuentamovimiento datos)  throws Exception;
	 
	String agregarDato(Cuentamovimiento datos)  throws Exception;

	String actualizarDato(Cuentamovimiento datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
