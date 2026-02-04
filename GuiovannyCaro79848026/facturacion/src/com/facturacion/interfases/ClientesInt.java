/*
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.interfases;


import com.facturacion.pojo.Clientes;
import java.util.List;

/**
 *
 * @author Lenovo
 */
public interface ClientesInt {
    
        public String CrearClientes(Clientes obj);
        
       public List<Clientes> listClientes();
       
    public List<Clientes> listByIdClientes(Integer idcliente);

    public String editClientes(Clientes obj,int id);

    public String deleteClientes(int cliente);

    public List<Clientes>  findByNomCliente(String nombre);
}
