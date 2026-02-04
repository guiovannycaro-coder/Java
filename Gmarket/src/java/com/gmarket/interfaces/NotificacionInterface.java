/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Notificacion;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface NotificacionInterface {
    List<Notificacion> devolveDatoById(int id)  throws Exception;

	Notificacion buscarDatoPorDato(Notificacion datos)  throws Exception;
	 
	String agregarDato(Notificacion datos)  throws Exception;

	String actualizarDato(Notificacion datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
