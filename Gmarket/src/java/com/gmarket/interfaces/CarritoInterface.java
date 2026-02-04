/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Carrito;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface CarritoInterface {
        List<Carrito> devolverListaCarrito() throws Exception;

	List<Carrito> devolverCarritoById(int id)  throws Exception;

	Carrito buscarCarritoPorDato(Carrito datos)  throws Exception;
	 
	String agregarCarrito(Carrito clientes)  throws Exception;

	String actualizarCarrito(Carrito clientes)  throws Exception;

	String eliminarCarrito(int id)  throws Exception;
}
