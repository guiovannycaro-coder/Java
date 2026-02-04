/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Barrio;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface BarrioInterfaces {
        List<Barrio> devolverListaBarrio() throws Exception;

	List<Barrio> devolverBarrioById(int id)  throws Exception;

	String agregarBarrio(Barrio clientes)  throws Exception;

	String actualizarBarrio(Barrio clientes)  throws Exception;
}

