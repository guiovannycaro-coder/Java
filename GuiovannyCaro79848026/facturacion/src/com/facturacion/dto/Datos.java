/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.dto;


import com.facturacion.facade.ClientesFacade;
import com.facturacion.facade.FacturaFacade;
import com.facturacion.facade.ProductoFacade;
import com.facturacion.facade.UsuariosFacade;
import com.facturacion.facade.detalleFacturaFacade;

import com.facturacion.interfases.datosCrud;
import com.facturacion.pojo.Clientes;
import com.facturacion.pojo.Factura;
import com.facturacion.pojo.Productos;
import com.facturacion.pojo.Usuarios;
import com.facturacion.pojo.detalleFactura;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
/**
 *
 * @author GCARO
 */
public class Datos implements datosCrud {

     ProductoFacade operacion = new  ProductoFacade();
     ClientesFacade operacionCliente = new  ClientesFacade();
     UsuariosFacade operacionUsuarios = new UsuariosFacade();
       FacturaFacade operacionFactura = new FacturaFacade();  
        detalleFacturaFacade operacionDetalleFactura = new   detalleFacturaFacade();  
       public final   String alerta = "";
    protected final Log log = LogFactory.getLog(this.getClass());
    private int maxUsuarios = 50;
    private int maxProductos = 100;
    private int maxClientes = 100;
    private Usuarios misusuarios[] = new Usuarios[maxUsuarios];
    private Productos misProductos[] = new Productos[maxProductos];
    private Clientes misClientes[] = new Clientes[maxClientes];
    private int contadorusuarios = 0;
    private int contadorproductos = 0;
    private int contadorclientes = 0;
    private int numFac = 0;

    public int getNumeroFac() {
        return numFac = operacionFactura.getnumFactura();
    }

    public void setNumeroFac(int numFac) {
        this.numFac = numFac;
    }

    public Datos() {

        cargarusuarios();

        cargarproductos();
        
        cargarclientes();

    }

    public int numerousuarios() {
        return contadorusuarios;

    }

    public int numeroproductos() {
        return contadorproductos;

    }

    public int numeroclientes() {
        return contadorclientes;

    }

    public Usuarios[] getUsuarios() {
        return misusuarios;
    }

    public Productos[] getProductos() {
        return misProductos;
    }

    public Clientes[] getClientes() {
        return misClientes;
    }

    @Override
    public boolean validarUsuario(String usuario, String clave) {
        boolean aux = false;

            if (operacionUsuarios.validaUsuario(usuario,clave)== true) {
                return true;
            }
        

        return aux;
    }

    @Override
    public int getPerfil(String usuario) {
                return operacionUsuarios.getPerfil(usuario);
    }

    @Override
    public String cambioclave(String usuario, String clave) {
    

          String alerta = "";

          alerta = operacionUsuarios.CambioclaveUsuarios(usuario, clave); 
        return alerta;
        
     

    }

    @Override
    public int posicionUsuario(String usuario) {

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getIdusuario().equals(usuario)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public int posicionProduco(String producto) {

         int pos =     operacion.buscarPosProducto(producto);
         
    
        return pos;
    }

    @Override
    public int posicionCliente(String cliente) {

   int pos =     operacionCliente.buscarPosCliente(cliente);
                
        return pos;
    }

    @Override
    public String agregarUsuario(Usuarios miUsuario) {

             String alerta = "";

          alerta = operacionUsuarios.CrearUsuarios(miUsuario); 
        return alerta;
        
    }

    @Override
     public String agregarProducto(Productos miProducto) {
             String alerta = "";

          alerta = operacion.CrearProducto(miProducto); 
        return alerta;
    }

    @Override
    public String agregarCliente(Clientes miCliente) {
        
          String alerta = "";

          alerta = operacionCliente.CrearClientes( miCliente); 
        return alerta;

    }
    

   
        public String  GrabarFactura(int numFac, int idcliente, Date txtfecha, String observacion, String direccionenvio, String telefono){
           String alerta = "";
            
           Factura f = new Factura();
            f.setIdfactura(numFac);
            f.setCliente(idcliente);
            f.setFecha(txtfecha);
            f.setObservacion(observacion);
            f.setDireccionenvio(direccionenvio);
            f.setTelefono(telefono);

                   
          alerta =  operacionFactura.CrearFactura(f); 
        return alerta;
    }
    
    public String  GrabarDetalleFactura(int numFac, int idcliente, String txtfecha, char c, String dato1, String dato2, String dato3, String dato4, String dato5){
           String alerta = "";
         
           detalleFactura df = new detalleFactura();
            df.setIdfactura(numFac);
           df.setCliente(idcliente);
            df.setFecha(txtfecha);
              df.setDato(c);
              df.setDato1(dato1);
              df.setDato2(dato2);
              df.setDato3(dato3);
              df.setDato4(dato4);
              df.setDato5(dato5);
                   
          alerta =  operacionDetalleFactura.CrearDetalleFactura(df); 
        return alerta;
    }

    @Override
    public String modificarUsuario(Usuarios miUsuario) {
        String alerta = "";
        alerta = operacionUsuarios.editUsuario(miUsuario); 
        return  alerta;
    }

    @Override
    public String modificarProducto(Productos miProducto) {
       
      
               
                  int id =  operacion.buscarByIdProducto(miProducto.getIdproducto());
          String alerta = "";
           alerta = operacion.editProducto(miProducto,id); 
        return  alerta;
    }

    @Override
    public String modificarCliente(Clientes miCliente) {

        String alerta = "";
               int id =  operacionCliente.buscarByIdcliente(miCliente);
                
           alerta = operacionCliente.editClientes(miCliente, id); 
        return  alerta;
        
    }

    @Override
    public String borrarUsuario(String pos) {
      String alerta = "";
           alerta = operacionUsuarios.deleteUsuario(pos); 
        return alerta;
    }

    @Override
    public String borrarProducto(int pos) {
      
           String alerta = "";
           alerta = operacion.deleteProducto(pos); 
        return alerta;
    }

    @Override
    public String borrarCliente(int pos) {
         String alerta = "";
           alerta = operacionCliente.deleteClientes(pos); 
        return alerta;
    }


  
    @Override
    public void cargarusuarios() {
        
         List<Usuarios> listarUsuarios = new ArrayList<>();
        listarUsuarios  = operacionUsuarios.listUsuarios();
           Usuarios miUsuario;

          for(Usuarios str : listarUsuarios)
             {

                 miUsuario = new Usuarios(str.getIdusuario(),str.getNombre(),str.getApellido(),str.getPerfil(),str.getContrasena());
         
                misusuarios[contadorusuarios] = miUsuario;
                contadorusuarios++;
        
                  
              }
}

     @Override
    public void cargarproductos() {
        List<Productos> listarProductos = new ArrayList<>();
        
        listarProductos  = operacion.listProducto();

          Productos miProducto;

          for(Productos str : listarProductos)
            {
                 miProducto = new Productos(str.getId(),str.getIdproducto(), str.getDescripcion(),str.getIva(), str.getPrecio(), str.getNota(),str.getCantidad());
                misProductos[contadorproductos] = miProducto;
                contadorproductos++;
            }
        }

    public Productos posProducto(int pos){
          Productos p;
        
          return  p  = operacion.listIdProducto(pos);
    
    }
 


    @Override
    public void cargarclientes() {
   
           List<Clientes> listarClientes = new ArrayList<>();
        
           listarClientes  = operacionCliente.listClientes();

          Clientes miCliente;

          for(Clientes str : listarClientes)
            {
                 miCliente = new Clientes(str.getId(),str.getIdcliente(), str.getIdtipo(), str.getNombres(),str.getApellidos(), str.getDireccion(), str.getTelefono(), str.getIdciudad(), str.getFechanacimiento(), str.getFechaingreso());
                misClientes[contadorclientes] = miCliente;
                contadorclientes++;
            }

    }



   

}
