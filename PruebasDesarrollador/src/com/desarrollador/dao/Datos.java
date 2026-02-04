/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.desarrollador.dao;

import com.desarrollador.clases.Clientes;
import com.desarrollador.clases.Peliculas;
import com.desarrollador.clases.Usuarios;
import com.desarrollador.interfaces.datosCrud;
import com.desarrollador.util.Utilidades;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class Datos implements datosCrud {

    private int maxUsuarios = 50;
    private int maxPeliculas = 100;
    private int maxClientes = 100;
    private Usuarios misusuarios[] = new Usuarios[maxUsuarios];
    private Peliculas misPeliculas[] = new Peliculas[maxPeliculas];
    private Clientes misClientes[] = new Clientes[maxClientes];

    private int contadorusuarios = 0;
    private int contadorpeliculas = 0;
    private int contadorclientes = 0;
    private int numFac = 0;

    public int getNumeroFac() {
        return numFac;
    }

    public void setNumeroFac(int numFac) {
        this.numFac = numFac;
    }

    public Datos() {
        cargarusuarios();
        cargarpeliculas();
        cargarclientes();
        cargarConfiguracion();
    }

    public int numerousuarios() {
        return contadorusuarios;

    }

    public int numeropeliculas() {
        return contadorpeliculas;

    }

    public int numeroclientes() {
        return contadorclientes;

    }

    public Usuarios[] getUsuarios() {
        return misusuarios;
    }

    public Peliculas[] getPeliculas() {
        return misPeliculas;
    }

    public Clientes[] getClientes() {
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
    public int posicionPelicula(String pelicula) {

        for (int i = 0; i < contadorpeliculas; i++) {

            if (misPeliculas[i].getIdpelicula().equals(pelicula)) {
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
    public String agregarUsuario(Usuarios miUsuario) {
        if (contadorusuarios == maxUsuarios) {

            return "se ha alcanzado el numero maximo de usuarios";
        }

        misusuarios[contadorusuarios] = miUsuario;
        contadorusuarios++;
        return "Usuario Agregado oorrectamente";
    }

    @Override
    public String agregarPelicula(Peliculas miPelicula) {
        if (contadorpeliculas == maxPeliculas) {

            return "se ha alcanzado el numero maximo de peliculas";
        }

        misPeliculas[contadorpeliculas] = miPelicula;
        contadorpeliculas++;
        return "Pelicula Agregado oorrectamente";
    }

    @Override
    public String agregarCliente(Clientes miCliente) {
        if (contadorclientes == maxClientes) {

            return "se ha alcanzado el numero maximo de clientes";
        }

        misClientes[contadorclientes] = miCliente;
        contadorclientes++;
        return "Cliente Agregado oorrectamente";
    }

    @Override
    public String modificarUsuario(Usuarios miUsuario, int pos) {
        misusuarios[pos].setNombre(miUsuario.getNombre());
        misusuarios[pos].setApellidos(miUsuario.getApellidos());
        misusuarios[pos].setContrasena(miUsuario.getContrasena());
        misusuarios[pos].setPerfil(miUsuario.getPerfil());

        return "Usuario modificado oorrectamente";
    }

    @Override
    public String modificarPelicula(Peliculas miPelicula, int pos) {
        misPeliculas[pos].setNombre(miPelicula.getNombre());
        misPeliculas[pos].setAutor(miPelicula.getAutor());
        misPeliculas[pos].setGenero(miPelicula.getGenero());
        misPeliculas[pos].setDuracion(miPelicula.getDuracion());
        misPeliculas[pos].setPrecio(miPelicula.getPrecio());
        misPeliculas[pos].setIva(miPelicula.getIva());
        misPeliculas[pos].setNota(miPelicula.getNota());
        misPeliculas[pos].setFechaPublicacion(miPelicula.getFechaPublicacion());

        return "Peliculas modificado oorrectamente";
    }

    @Override
    public String modificarCliente(Clientes miCliente, int pos) {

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
    public String borrarPelicula(int pos) {
        for (int i = pos; i < contadorpeliculas - 1; i++) {
            misPeliculas[i] = misPeliculas[i + 1];
        }
        contadorpeliculas--;
        return "Peliculas eliminado oorrectamente";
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
        GrabarPeliculas();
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
    public void GrabarPeliculas() {
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("Data/peliculas.txt");
            pw = new PrintWriter(fw);

            for (int i = 0; i < contadorpeliculas; i++) {
                pw.println(misPeliculas[i].toString());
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

                Usuarios miusuario;

                miusuario = new Usuarios(iDUsuario, nombre, apellidos, perfil, contrasena);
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

                Clientes miCliente;

                miCliente = new Clientes(idcliente, IdTipo, Nombres, Apellidos, Direccion, Telefono, IdCiudad, FechaNacimiento, FechaIngreso);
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
    public void cargarpeliculas() {
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        try {
            archivo = new File("Data/peliculas.txt");
            fr = new FileReader(archivo);

            br = new BufferedReader(fr);
            int pos;
            String aux;
            String linea;

            String idpelicula;
            String nombre;
            String autor;
            String genero;
            String duracion;
            int precio;
            int iva;//0 = 0%,1=10%,2=16%,3=19%
            String nota;
            Date FechaPublicacion;

            while ((linea = br.readLine()) != null) {

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                idpelicula = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                nombre = aux;
                linea = linea.substring(pos + 1);
                
                    pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                autor = aux;
                linea = linea.substring(pos + 1);
                
                    pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                genero = aux;
                linea = linea.substring(pos + 1);
                
                          pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                duracion = aux;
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
                
                 pos = linea.indexOf('|');
                aux = linea.substring(0, pos);
                FechaPublicacion = Utilidades.stringtodate(aux);
                linea = linea.substring(pos + 1);

                Peliculas miPelicula;

                miPelicula = new Peliculas(idpelicula, nombre, autor, genero, duracion,precio,iva,nota,FechaPublicacion);
                misPeliculas[contadorpeliculas] = miPelicula;
                contadorpeliculas++;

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
