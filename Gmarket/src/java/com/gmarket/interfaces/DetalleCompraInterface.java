/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.DetalleCompra;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface DetalleCompraInterface {
      List<DetalleCompra> devolveDatoById(int id)  throws Exception;

	DetalleCompra buscarDatoPorDato(DetalleCompra datos)  throws Exception;
	 
	String agregarDato(DetalleCompra datos)  throws Exception;

	String actualizarDato(DetalleCompra datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
