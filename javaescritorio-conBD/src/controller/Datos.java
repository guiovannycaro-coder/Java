/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package clases;

import java.util.Date;

/**
 *
 * @author WCARO
 */
public class Datos {

    private int maxUsuarios = 50;
    private int maxProductos = 100;
    private int maxClientes = 100;
    private Usuario misusuarios[] = new Usuario[maxUsuarios];
    private Producto misProductos[] = new Producto[maxProductos];
    private Cliente misClientes[] = new Cliente[maxClientes];
    private int contadorusuarios = 0;
    private int contadorproductos = 0;
    private int contadorclientes = 0;

    public Datos() {

        Usuario miusuario;

        miusuario = new Usuario("zulu", "juan  Carlos", "Zuluaga Cardona", 1, "123");
        misusuarios[contadorusuarios] = miusuario;
        contadorusuarios++;

        miusuario = new Usuario("pepe", "pedro", "infante", 2, "123");
        misusuarios[contadorusuarios] = miusuario;
        contadorusuarios++;

        miusuario = new Usuario("juan", "avila", "caicedo", 1, "123");
        misusuarios[contadorusuarios] = miusuario;
        contadorusuarios++;

        Producto miProducto;

        miProducto = new Producto("1", "Coca Cola", 1200, 0, "");
        misProductos[contadorproductos] = miProducto;
        contadorproductos++;

        miProducto = new Producto("2", "Pan de leche", 800, 1, "se vende mejor caliente");
        misProductos[contadorproductos] = miProducto;
        contadorproductos++;

        miProducto = new Producto("3", "salchichon senu * 500", 3500, 1, "recomendado comer con limon");
        misProductos[contadorproductos] = miProducto;
        contadorproductos++;

        Cliente miCliente;

        miCliente = new Cliente("1", 1, "Juan Carlos", "Caro", "Calle Falsa 123", "3451265", 1, Utilidades.stringtodate("2017/12/01"), Utilidades.stringtodate("2017/12/01"));
        misClientes[contadorclientes] = miCliente;
        contadorclientes++;

        miCliente = new Cliente("2", 2, "Felipe", "Caro", "Cr 123 No 45 12", "3451265", 2, Utilidades.stringtodate("2010/10/01"), Utilidades.stringtodate("2010/10/01"));
        misClientes[contadorclientes] = miCliente;
        contadorclientes++;

        miCliente = new Cliente("3", 3, "Sergio", "Segura", "Cr 3 No 45 1", "7512227", 3, Utilidades.stringtodate("2010/04/01"), Utilidades.stringtodate("2010/07/01"));
        misClientes[contadorclientes] = miCliente;
        contadorclientes++;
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

    public Usuario[] getUsuarios() {
        return misusuarios;
    }

    public Producto[] getProductos() {
        return misProductos;
    }

    public Cliente[] getClientes() {
        return misClientes;
    }

    public boolean validarUsuario(String usuario, String clave) {
        boolean aux = false;

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario) && misusuarios[i].getContrasena().equals(clave)) {
                return true;
            }
        }

        return false;
    }

    public int posicionUsuario(String usuario) {

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
                return i;
            }
        }

        return -1;
    }

    public int posicionProduco(String producto) {

        for (int i = 0; i < contadorproductos; i++) {

            if (misProductos[i].getIdproducto().equals(producto)) {
                return i;
            }
        }

        return -1;
    }

    public int posicionCliente(String cliente) {

        for (int i = 0; i < contadorclientes; i++) {

            if (misClientes[i].getIdcliente().equals(cliente)) {
                return i;
            }
        }

        return -1;
    }

    public String agregarUsuario(Usuario miUsuario) {
        if (contadorusuarios == maxUsuarios) {

            return "se ha alcanzado el numero maximo de usuarios";
        }

        misusuarios[contadorusuarios] = miUsuario;
        contadorusuarios++;
        return "Usuario Agregado oorrectamente";
    }

    
     public int getPerfil(String usuario){
    for(int i= 0;i<contadorusuarios;i++){
       if(misusuarios[i].getiDUsuario().equals(usuario)){
        return misusuarios[i].getPerfil();
        }
      }
    return -1;
    }
     
    public String agregarProducto(Producto miProducto) {
        if (contadorproductos == maxProductos) {

            return "se ha alcanzado el numero maximo de productos";
        }

        misProductos[contadorproductos] = miProducto;
        contadorproductos++;
        return "Producto Agregado oorrectamente";
    }

    public String agregarCliente(Cliente miCliente) {
        if (contadorclientes == maxClientes) {

            return "se ha alcanzado el numero maximo de clientes";
        }

        misClientes[contadorclientes] = miCliente;
        contadorclientes++;
        return "Cliente Agregado oorrectamente";
    }

    public String modificarUsuario(Usuario miUsuario, int pos) {
        misusuarios[pos].setNombre(miUsuario.getNombre());
        misusuarios[pos].setApellidos(miUsuario.getApellidos());
        misusuarios[pos].setContrasena(miUsuario.getContrasena());
        misusuarios[pos].setPerfil(miUsuario.getPerfil());

        return "Usuario modificado oorrectamente";
    }

    public String modificarProducto(Producto miProducto, int pos) {
        misProductos[pos].setDescripcion(miProducto.getDescripcion());
        misProductos[pos].setIva(miProducto.getIva());
        misProductos[pos].setNota(miProducto.getNota());
        misProductos[pos].setPrecio(miProducto.getPrecio());

        return "Producto modificado oorrectamente";
    }

    public String modificarCliente(Cliente miCliente, int pos) {

        misClientes[pos].setIdTipo(miCliente.getIdTipo());
        misClientes[pos].setNombres(miCliente.getNombres());
        misClientes[pos].setApellidos(miCliente.getApellidos());
        misClientes[pos].setDireccion(miCliente.getDireccion());
        misClientes[pos].setTelefono(miCliente.getTelefono());
        misClientes[pos].setIdCiudad(miCliente.getIdCiudad());

        misClientes[pos].setFechaNacimiento(miCliente.getFechaNacimiento());
        misClientes[pos].setFechaIngreso(miCliente.getFechaIngreso());

        return "Cliente modificado oorrectamente";
    }

    public String borrarUsuario(int pos) {
        for (int i = pos; i < contadorusuarios - 1; i++) {
            misusuarios[i] = misusuarios[i + 1];
        }
        contadorusuarios--;
        return "Usuario eliminado oorrectamente";
    }

    public String borrarProducto(int pos) {
        for (int i = pos; i < contadorproductos - 1; i++) {
            misProductos[i] = misProductos[i + 1];
        }
        contadorproductos--;
        return "Producto eliminado oorrectamente";
    }

    public String borrarCliente(int pos) {
        for (int i = pos; i < contadorclientes - 1; i++) {
            misClientes[i] = misClientes[i + 1];
        }
        contadorclientes--;
        return "Cliente eliminado oorrectamente";
    }
}
