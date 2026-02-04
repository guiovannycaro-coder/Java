/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.Dao;

import com.gmarket.interfaz.CrudUsuario;
import com.gmarket.pojos.Usuario;

import com.sun.org.apache.bcel.internal.generic.F2D;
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
public class usuarioDao implements CrudUsuario {

    public int maxUsuarios = 50;
    public Usuario misusuarios[] = new Usuario[maxUsuarios];
    public int contadorusuarios = 0;

    public usuarioDao() {
        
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
    }

    
    @Override
    public int numerousuarios() {
        return contadorusuarios;
    }

    @Override
    public Usuario[] getUsuarios() {
        return misusuarios;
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
    public int posicionUsuario(String usuario) {
        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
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
    public String modificarUsuario(Usuario miUsuario, int pos) {
        misusuarios[pos].setNombre(miUsuario.getNombre());
        misusuarios[pos].setApellidos(miUsuario.getApellidos());
        misusuarios[pos].setContrasena(miUsuario.getContrasena());
        misusuarios[pos].setPerfil(miUsuario.getPerfil());

        return "Usuario modificado oorrectamente";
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
    
         public int getPerfil(String usuario) {
        int aux = -1;

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
                return misusuarios[i].getPerfil();
            }
        }

        return aux;
    }
         
         
       public void GrabarUsuario() {

        GrabarUsuarios();

    }
       
            
      public void cambioclave(String usuario,String clave) {
        int aux = -1;

        for (int i = 0; i < contadorusuarios; i++) {

            if (misusuarios[i].getiDUsuario().equals(usuario)) {
                misusuarios[i].setContrasena(clave);
                return;
            }
        }

    }

}
