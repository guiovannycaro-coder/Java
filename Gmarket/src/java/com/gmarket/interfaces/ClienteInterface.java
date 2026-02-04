/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Cliente;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface ClienteInterface {
      List<Cliente> devolverListaDatos() throws Exception;

	List<Cliente> devolveDatoById(int id)  throws Exception;

	Cliente buscarDatoPorDato(Cliente datos)  throws Exception;
	 
	String agregarDato(Cliente clientes)  throws Exception;

	String actualizarDato(Cliente clientes)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
