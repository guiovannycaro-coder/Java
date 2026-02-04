/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.controller;

import com.facturacion.Util.Utilidades;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Date;
import com.facturacion.interfaces.datosCrud;
import com.facturacion.models.Cliente;
import com.facturacion.models.Producto;
import com.facturacion.models.Usuario;

/**
 *
 * @author GCARO
 */
public class Datos implements datosCrud {

    private int maxUsuarios = 50;
    private int maxProductos = 100;
    private int maxClientes = 100;
    private Usuario misusuarios[] = new Usuario[maxUsuarios];
    private Producto misProductos[] = new Producto[maxProductos];
    private Cliente misClientes[] = new Cliente[maxClientes];
    private int contadorusuarios = 0;
    private int contadorproductos = 0;
    private int contadorclientes = 0;
    private int numFac = 0;

    public int getNumeroFac() {
        return numFac;
    }

    public void setNumeroFac(int numFac) {
        this.numFac = numFac;
    }

    public Datos() {

        /* 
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
         */
        cargarusuarios();

        cargarproductos();
        /*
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
         */

        cargarclientes();
        /*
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

         */

        cargarConfiguracion();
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

    @Override
    public boolean validarUsuario(String usuario, String clave) {
        boolean aux = false;

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario) && misusuarios[i].getContrasena().equals(clave)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int getPerfil(String usuario) {
        int aux = -1;

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
                return misusuarios[i].getPerfil();
            }
        }

        return aux;
    }

    @Override
    public void cambioclave(String usuario, String clave) {
        int aux = -1;

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
                misusuarios[i].setContrasena(clave);
                return;
            }
        }

    }

    @Override
    public int posicionUsuario(String usuario) {

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public int posicionProduco(String producto) {

        for (int i = 0; i < contadorproductos; i++) {

            if (misProductos[i].getIdproducto().equals(producto)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public int posicionCliente(String cliente) {

        for (int i = 0; i < contadorclientes; i++) {

            if (misClientes[i].getIdcliente().equals(cliente)) {
                return i;
            }
        }

        return -1;
    }

    @Override
    public String agregarUsuario(Usuario miUsuario) {
        if (contadorusuarios == maxUsuarios) {

            return "se ha alcanzado el numero maximo de usuarios";
        }

        misusuarios[contadorusuarios] = miUsuario;
        contadorusuarios++;
        return "Usuario Agregado oorrectamente";
    }

    @Override
    public String agregarProducto(Producto miProducto) {
        if (contadorproductos == maxProductos) {

            return "se ha alcanzado el numero maximo de productos";
        }

        misProductos[contadorproductos] = miProducto;
        contadorproductos++;
        return "Producto Agregado oorrectamente";
    }

    @Override
    public String agregarCliente(Cliente miCliente) {
        if (contadorclientes == maxClientes) {

            return "se ha alcanzado el numero maximo de clientes";
        }

        misClientes[contadorclientes] = miCliente;
        contadorclientes++;
        return "Cliente Agregado oorrectamente";
    }

    @Override
    public String modificarUsuario(Usuario miUsuario, int pos) {
        misusuarios[pos].setNombre(miUsuario.getNombre());
        misusuarios[pos].setApellidos(miUsuario.getApellidos());
        misusuarios[pos].setContrasena(miUsuario.getContrasena());
        misusuarios[pos].setPerfil(miUsuario.getPerfil());

        return "Usuario modificado oorrectamente";
    }

    @Override
    public String modificarProducto(Producto miProducto, int pos) {
        misProductos[pos].setDescripcion(miProducto.getDescripcion());
        misProductos[pos].setIva(miProducto.getIva());
        misProductos[pos].setNota(miProducto.getNota());
        misProductos[pos].setPrecio(miProducto.getPrecio());

        return "Producto modificado oorrectamente";
    }

    @Override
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

    @Override
    public String borrarUsuario(int pos) {
        for (int i = pos; i < contadorusuarios - 1; i++) {
            misusuarios[i] = misusuarios[i + 1];
        }
        contadorusuarios--;
        return "Usuario eliminado oorrectamente";
    }

    @Override
    public String borrarProducto(int pos) {
        for (int i = pos; i < contadorproductos - 1; i++) {
            misProductos[i] = misProductos[i + 1];
        }
        contadorproductos--;
        return "Producto eliminado oorrectamente";
    }

    @Override
    public String borrarCliente(int pos) {
        for (int i = pos; i < contadorclientes - 1; i++) {
            misClientes[i] = misClientes[i + 1];
        }
        contadorclientes--;
        return "Cliente eliminado oorrectamente";
    }

    @Override
    public void GrabarTodo() {

        GrabarUsuarios();
        GrabarClientes();
        GrabarProductos();
        GrabarConfiguracion();
    }

    @Override
    public void GrabarUsuarios() {
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("Data/usuarios.txt");
            pw = new PrintWriter(fw);

            for (int i = 0; i < contadorusuarios; i++) {
                pw.println(misusuarios[i].toString());
            }
        } catch (Exception err1) {
            err1.printStackTrace();
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception err2) {
                err2.printStackTrace();
            }

        }

    }

    @Override
    public void GrabarClientes() {

        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("Data/clientes.txt");
            pw = new PrintWriter(fw);

            for (int i = 0; i < contadorclientes; i++) {
                pw.println(misClientes[i].toString());
            }
        } catch (Exception err1) {
            err1.printStackTrace();
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception err2) {
                err2.printStackTrace();
            }

        }
    }

    @Override
    public void GrabarProductos() {
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("Data/productos.txt");
            pw = new PrintWriter(fw);

            for (int i = 0; i < contadorproductos; i++) {
                pw.println(misProductos[i].toString());
            }
        } catch (Exception err1) {
            err1.printStackTrace();
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception err2) {
                err2.printStackTrace();
            }

        }
    }

    @Override
    public void cargarusuarios() {
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        try {
            archivo = new File("Data/usuarios.txt");
            fr = new FileReader(archivo);

            br = new BufferedReader(fr);
            int pos;
            String aux;
            String linea;
            String iDUsuario;
            String nombre;
            String apellidos;
            int perfil;
            String contrasena;

            while ((linea = br.readLine()) != null) {

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                iDUsuario = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                nombre = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                apellidos = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                perfil = new Integer(aux);
                linea = linea.substring(pos + 1);

                contrasena = linea;

                Usuario miusuario;

                miusuario = new Usuario(iDUsuario, nombre, apellidos, perfil, contrasena);
                misusuarios[contadorusuarios] = miusuario;
                contadorusuarios++;

            }
        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {

            try {

                if (fr != null) {
                    fr.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();

            }

        }

    }

    @Override
    public void cargarproductos() {
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        try {
            archivo = new File("Data/productos.txt");
            fr = new FileReader(archivo);

            br = new BufferedReader(fr);
            int pos;
            String aux;
            String linea;

            String idproducto;
            String descripcion;
            int precio;
            int iva;//0 = 0%,1=10%,2=16%,3=19%
            String nota;

            while ((linea = br.readLine()) != null) {

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                idproducto = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                descripcion = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                precio = new Integer(aux);
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                iva = new Integer(aux);
                linea = linea.substring(pos + 1);

                nota = linea;

                Producto miProducto;

                miProducto = new Producto(idproducto, descripcion, precio, iva, nota);
                misProductos[contadorproductos] = miProducto;
                contadorproductos++;

            }
        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {

            try {

                if (fr != null) {
                    fr.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();

            }

        }

    }

    @Override
    public void cargarclientes() {
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        try {
            archivo = new File("Data/clientes.txt");
            fr = new FileReader(archivo);

            br = new BufferedReader(fr);
            int pos;
            String aux;
            String linea;
            String idcliente;
            int IdTipo;
            String Nombres;
            String Apellidos;
            String Direccion;
            String Telefono;
            int IdCiudad;
            Date FechaNacimiento;
            Date FechaIngreso;

            while ((linea = br.readLine()) != null) {

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                idcliente = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                IdTipo = new Integer(aux);
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                Nombres = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                Apellidos = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                Direccion = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                Telefono = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                IdCiudad = new Integer(aux);
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                FechaNacimiento = Utilidades.stringtodate(aux);
                linea = linea.substring(pos + 1);

                FechaIngreso = Utilidades.stringtodate(linea);

                Cliente miCliente;

                miCliente = new Cliente(idcliente, IdTipo, Nombres, Apellidos, Direccion, Telefono, IdCiudad, FechaNacimiento, FechaIngreso);
                misClientes[contadorclientes] = miCliente;
                contadorclientes++;

            }
        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {

            try {

                if (fr != null) {
                    fr.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();

            }

        }

    }

    @Override
    public void cargarConfiguracion() {
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        try {
            archivo = new File("Data/configuracion.ini");
            fr = new FileReader(archivo);

            br = new BufferedReader(fr);

            String linea;

            while ((linea = br.readLine()) != null) {

                if (linea.startsWith("FacturaActual=")) {
                    numFac = new Integer(linea.substring(14));
                }

            }
        } catch (Exception e1) {
            e1.printStackTrace();
        } finally {

            try {

                if (fr != null) {
                    fr.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();

            }

        }

    }

    @Override
    public void GrabarConfiguracion() {
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("Data/configuracion.ini");
            pw = new PrintWriter(fw);

            pw.println("[General]");
            pw.println("FacturaActual=" + numFac);
        } catch (Exception err1) {
            err1.printStackTrace();
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (Exception err2) {
                err2.printStackTrace();
            }

        }
    }



}
