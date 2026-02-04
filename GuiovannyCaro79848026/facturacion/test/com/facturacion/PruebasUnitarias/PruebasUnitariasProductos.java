/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.PruebasUnitarias;

import com.facturacion.Util.Utilidades;
import com.facturacion.pojo.Productos;
import com.facturacion.dto.Datos;
import com.facturacion.pojo.Clientes;
import com.facturacion.pojo.Usuarios;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import static org.mockito.Mockito.mock;






/**
 *
 * @author Lenovo
 */

public class PruebasUnitariasProductos {
    
  private  Productos miProducto ;
  private  Clientes miCliente ;
  private  Usuarios  miUsuario ;
  private   Datos datos;
@Before
public void  setup(){
     miProducto = mock(Productos.class);
    
     miProducto = new  Productos("4", "Panela", 25000, 19, "de origen de caña",5);
     miUsuario = new Usuarios("juan", "juan  Carlos", "Castro", 1, "123");
     miCliente = new Clientes("1", 1, "juan  Carlos", "Castro", "Calle Falsa 123", "3451265", 1, Utilidades.stringtodate("2017/12/01"), Utilidades.stringtodate("2017/12/01"));
}

    public PruebasUnitariasProductos() {
        
    }
    
      @Test
      public void testCrearProducto(){
         Productos  mProducto = new  Productos("4", "Panela", 25000, 19, "de origen de caña",6);
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido ingresado";
         Assert.assertEquals(respuesta, instance.agregarProducto(mProducto));
     
      }
      
   

      @Test
      public void testModificarProducto(){
         Productos  mProducto = new  Productos("4", "Panela De Caña", 20000, 16, "de origen de aveja",4);
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido editado";
         Assert.assertEquals(respuesta, instance.modificarProducto(mProducto));
     
      }
      
         @Test
      public void testBorrarProducto(){
         int dato = 4;
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido eliminado";
         Assert.assertEquals(respuesta, instance.borrarProducto(dato));
     
      }
      
            @Test
      public void testCrearCliente(){
         Clientes  mCliente = new Clientes("1", 1, "juan  Carlos", "Castro", "Calle Falsa 123", "3451265", 1, Utilidades.stringtodate("2017/12/01"), Utilidades.stringtodate("2017/12/01"));
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido ingresado";
         Assert.assertEquals(respuesta, instance.agregarCliente(mCliente));
     
      }

      @Test
      public void testModificarCliente(){
         Clientes  mCliente = new Clientes("1", 1, "juan  Carlos", "Castro", "Calle Falsa 123", "3451265", 1, Utilidades.stringtodate("2017/12/01"), Utilidades.stringtodate("2017/12/01"));
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido editado";
         Assert.assertEquals(respuesta, instance.modificarCliente(mCliente));
     
      }
      
         @Test
      public void testBorrarCliente(){
         int dato = 1;
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido eliminado";
         Assert.assertEquals(respuesta, instance.borrarCliente(dato));
     
      }
      
        @Test
      public void testCrearUsuario(){
         Usuarios  mUsuario =new Usuarios("pedro", "pedro  Carlos", "Castro", 1, "123");
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido ingresado";
         Assert.assertEquals(respuesta, instance.agregarUsuario(mUsuario));
     
      }

      @Test
      public void testModificarUsuario(){
         Usuarios  mUsuario = new Usuarios("pedro", "pedro  Carlos", "Castro Caro", 1, "1234");
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido editado";
         Assert.assertEquals(respuesta, instance.modificarUsuario(mUsuario));
     
      }
      
         @Test
      public void testBorrarUsuario(){
         String dato = "pedro";
         Datos instance = new Datos();
         String respuesta = "El registro  ha sido Eliminado";
         Assert.assertEquals(respuesta, instance.borrarUsuario(dato));   
      }
}
