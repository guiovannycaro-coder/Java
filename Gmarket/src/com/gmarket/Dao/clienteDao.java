/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.Dao;

import com.gmarket.Util.Utilidades;
import com.gmarket.interfaz.CrudClientes;
import com.gmarket.pojos.Cliente;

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
public class clienteDao implements CrudClientes {

    private int maxClientes = 100;
    private Cliente misClientes[] = new Cliente[maxClientes];
    private int contadorclientes = 0;

    @Override
    public int numeroclientes() {
        return contadorclientes;
    }

    @Override
    public Cliente[] getClientes() {
        return misClientes;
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
    public String agregarCliente(Cliente miCliente) {
        if (contadorclientes == maxClientes) {

            return "se ha alcanzado el numero maximo de clientes";
        }

        misClientes[contadorclientes] = miCliente;
        contadorclientes++;
        return "Cliente Agregado oorrectamente";
    }

    @Override
    public String modificarCliente(Cliente miCliente, int pos) {
        misClientes[pos].setIdTipo(miCliente.getIdTipo());
        misClientes[pos].setNombres(miCliente.getNombres());
        misClientes[pos].setApellidos(miCliente.getApellidos());
        misClientes[pos].setDireccion(miCliente.getDireccion());
        misClientes[pos].setTelefono(miCliente.getTelefono());
        misClientes[pos].setIdCiudad(miCliente.getIdCiudad());

    

        return "Cliente modificado oorrectamente";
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

                miCliente = new Cliente(idcliente, IdTipo, Nombres, Apellidos, Direccion, Telefono, IdCiudad);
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

    public void GrabarCliente() {

         GrabarClientes();

    }

}
