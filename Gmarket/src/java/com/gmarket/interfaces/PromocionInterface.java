/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Promocion;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface PromocionInterface {
              List<Promocion> devolveDatoById(int id)  throws Exception;

	Promocion buscarDatoPorDato(Promocion datos)  throws Exception;
	 
	String agregarDato(Promocion datos)  throws Exception;

	String actualizarDato(Promocion datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
