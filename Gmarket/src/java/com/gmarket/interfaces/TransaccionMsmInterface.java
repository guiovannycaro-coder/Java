/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaces;

import com.gmarket.models.Transmensajetexto;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface TransaccionMsmInterface {
     List<Transmensajetexto> devolveDatoById(int id)  throws Exception;

	Transmensajetexto buscarDatoPorDato(Transmensajetexto datos)  throws Exception;
	 
	String agregarDato(Transmensajetexto datos)  throws Exception;

	String actualizarDato(Transmensajetexto datos)  throws Exception;

	String eliminarDato(int id)  throws Exception;
}
