/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Cuenta;
import java.util.List;




/**
 *
 * @author guiovanny
 */

public interface CuentaInterface  {
	List<Cuenta> devolveDatoById(int id)  throws Exception;

	Cuenta buscarDatoPorDato(Cuenta datos)  throws Exception;
	 
	String agregarDato(Cuenta datos)  throws Exception;

	String actualizarDato(Cuenta datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
    
}
