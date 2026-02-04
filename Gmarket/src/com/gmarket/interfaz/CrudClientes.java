/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.interfaz;

import com.gmarket.pojos.Cliente;

/**
 *
 * @author Lenovo
 */
public interface CrudClientes {

    public int numeroclientes();

    public Cliente[] getClientes();

    public int posicionCliente(String cliente);

    public String agregarCliente(Cliente miCliente);

    public String modificarCliente(Cliente miCliente, int pos);

    public String borrarCliente(int pos);

    public void GrabarClientes();

    public void cargarclientes();
}
