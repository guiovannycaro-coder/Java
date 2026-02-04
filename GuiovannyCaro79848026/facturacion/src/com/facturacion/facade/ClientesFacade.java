/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.facade;


import com.facturacion.Util.Utilidades;
import com.facturacion.interfases.ClientesInt;
import com.facturacion.dto.ClientesDto;
import com.facturacion.pojo.Clientes;
import java.util.ArrayList;
import java.util.List;



/**
 *
 * @author Lenovo
 */
public class ClientesFacade implements ClientesInt {

        @Override
     public List<Clientes> listClientes()
        {
        
          ClientesDto client= new ClientesDto();
            ArrayList<Clientes> list = new ArrayList<>();
                String sql = "select * from clientes "
                + " ORDER BY id ASC ";
                     return   client.consListClientes(sql);
  
    }
    
     public int buscarByIdcliente(Clientes obj){
      ClientesDto  client = new ClientesDto();
            String sql = "select id from clientes "
                + " where idcliente = "+obj.getIdcliente()+"";
                     return  client.consByIdcliente(sql);
      
     }
     
        public int buscarPosCliente(String cliente){
      ClientesDto  client = new ClientesDto();
            String sql = "select id from clientes "
                + " where idcliente = '"+cliente+"'";
                     return  client.consByIdcliente(sql);
      
     }  
     
    @Override
    public String CrearClientes(Clientes obj) {
     ClientesDto clie = new ClientesDto();
      String alert = "";
        String sql = "iNSERT INTO  clientes "
                + " (idcliente,"
                + " idtipo ,"
                + " nombres,"
                + "apellidos,"
                   + "direccion,"
                   + "telefono,"
                   + "idciudad,"
                   + "fechanacimiento,"
                + "fechaingreso  ) values "
                + " ('" + obj.getIdcliente()+ "'  ,"
                + " '" + obj.getIdtipo()+ "'  ,"
                + " '" + obj.getNombres()+ " ' ,"
                + " '" + obj.getApellidos()+ "'  ,"
                + " '" + obj.getDireccion()+ "'  ,"
                + " '" + obj.getTelefono()+ "'  ,"
                + " '" + obj.getIdciudad()+ "'  ,"
                + " '" + Utilidades.formatodate(obj.getFechanacimiento())+ "'  ,"
                + " '" + Utilidades.formatodate(obj.getFechaingreso())+ "' ) ; ";
        System.out.println("cons cliente " + sql);
        alert = clie.crearCliente(sql);

        return alert;

     
    }

    @Override
    public List<Clientes> listByIdClientes(Integer idcliente) {
        
          ClientesDto clie = new ClientesDto();
            ArrayList<Clientes> list = new ArrayList<>();
                String sql = "select * from clientes "
                + " WHERE "
                + " idcliente = " + idcliente+ " ORDER BY id ASC ";
                     return   clie.consListClientes(sql);
  
    }

    @Override
    public String editClientes(Clientes obj,int id) {
     ClientesDto clie = new ClientesDto();
      String alert = "";
        String sql = "UPDATE clientes SET "
                 + " idcliente = '" + obj.getIdcliente()+ "'  ,"
                + " idtipo = '" + obj.getIdtipo()+ "'  ,"
                + " nombres =   '" + obj.getNombres()+ " ' ,"
                + " apellidos ='" + obj.getApellidos()+ "'  ,"
                + " direccion = '" + obj.getDireccion()+ "'  ,"
                + " telefono = '" + obj.getTelefono()+ "'  ,"
                + " idciudad = '" + obj.getIdciudad()+ "'  ,"
                + " fechanacimiento =  '" + Utilidades.formatodate(obj.getFechanacimiento())+ "'  ,"
                + " fechaingreso =  '" + Utilidades.formatodate(obj.getFechaingreso())+ "'  "
                + " WHERE "
                + " id = " +id+ "";
        System.out.println("modifica cliente  " + sql);
        alert = clie.editarCliente(sql);

        return alert;
    }

    @Override
    public String deleteClientes(int cliente) {
        ClientesDto clie = new ClientesDto();
      String alert = "";
        String sql = "delete  from clientes "
                + " WHERE "
                + "id"
                + ""
                + " =  " + cliente+ " ";

        alert = clie.eliminarCliente(sql);

        return alert;
    }

    @Override
    public  List<Clientes> findByNomCliente(String nombre) {
        ClientesDto prod = new ClientesDto();
                String sql = "select id from clientes "
                + " WHERE "
                + " nombres = " +nombre+ " ";
                
                return   prod.consListClientes(sql);
    }
    
        public  int findIdByNomCliente(String nombre) {
        ClientesDto prod = new ClientesDto();
                String sql = "select id from clientes "
                + " WHERE "
                + " nombres = '" +nombre+ "' ";
                System.out.println("id cliente  " + sql);
                return   prod.consIdClientes(sql);
    }
    
}
