/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.dao;

import com.gmarket.interfaces.BarrioInterfaces;
import com.gmarket.models.Barrio;
import com.gmarket.util.executeQueryBD;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public class BarrioDao implements BarrioInterfaces{

    executeQueryBD query = new executeQueryBD();
    ResultSet resulSelect;
    
    @Override
    public List<Barrio> devolverListaBarrio() throws Exception {
       	ArrayList<Barrio> list = new ArrayList<>();
		String sql = "select * from barrio";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Barrio cli = new Barrio();
			cli.setIdbarrio(resulSelect.getInt("idbarrio"));
			cli.setIdlocalidad(resulSelect.getInt("idLocalidad"));
			cli.setCodoficial(resulSelect.getString("codoficial"));
			cli.setNombre(resulSelect.getString("nombre"));
			cli.setObservaciones(resulSelect.getString("observaciones"));
			cli.setLatitud(resulSelect.getDouble("latitud"));
			cli.setLongitud(resulSelect.getDouble("longitud"));
			list.add(cli);
		}
		return list;
    }

    @Override
    public List<Barrio> devolverBarrioById(int id) throws Exception {
       ArrayList<Barrio> list = new ArrayList<>();
		String sql = "select * from barrio where idbarrio = '" + id + "' ";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Barrio cli = new Barrio();
			cli.setIdbarrio(resulSelect.getInt("idbarrio"));
			cli.setIdlocalidad(resulSelect.getInt("idLocalidad"));
			cli.setCodoficial(resulSelect.getString("codoficial"));
			cli.setNombre(resulSelect.getString("nombre"));
			cli.setObservaciones(resulSelect.getString("observaciones"));
			cli.setLatitud(resulSelect.getDouble("latitud"));
			cli.setLongitud(resulSelect.getDouble("longitud"));
			list.add(cli);
		}
		return list;
    }

   

    @Override
    public String agregarBarrio(Barrio cli) throws Exception {
      String validaIngreso;
		String sql = "insert into  barrio (idLocalidad,codoficial,nombre,observaciones"
				+ ",latitud,longitud) " + "values('" + cli.getIdlocalidad() + "','" + cli.getCodoficial() + "','"
				+ cli.getNombre() + "'," + "'" + cli.getObservaciones() + "'," + cli.getLatitud() + ","
				+ cli.getLongitud() + ")  ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
    }

    @Override
    public String actualizarBarrio(Barrio cli) throws Exception {
       String validaIngreso;
		String sql = "Update   clientes SET "
				+ "idlocalidad = '" + cli.getIdlocalidad() + "',"
				+ "codoficial = '" +  cli.getCodoficial() + "',"
				+ "nombre = '" + cli.getNombre() + "',"
				+ "observaciones = '" + cli.getObservaciones() + "',"
				+ "latitud = '" + cli.getLatitud() + "',"
				+ "longitud = '" +  cli.getLongitud() + "' "
				+ " WHERE idbarrio = " + cli.getIdbarrio() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
    }

  
    
}
