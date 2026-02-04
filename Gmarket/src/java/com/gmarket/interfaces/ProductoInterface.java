/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Producto;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface ProductoInterface {
          List<Producto> devolveDatoById(int id)  throws Exception;

	Producto buscarDatoPorDato(Producto datos)  throws Exception;
	 
	String agregarDato(Producto datos)  throws Exception;

	String actualizarDato(Producto datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
