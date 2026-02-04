/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.desarrollador.clases;

import java.util.Date;

/**
 *
 * @author Lenovo
 */
public class Peliculas {
            private String idpelicula;
            private String nombre;
             private String autor;
             private String genero;
             private String duracion;
             private int precio;
             private int iva;//0 = 0%,1=10%,2=16%,3=19%
             private String nota;
             private Date FechaPublicacion;

    public Peliculas(String idpelicula, String nombre, String autor, String genero, String duracion, int precio, int iva, String nota, Date FechaPublicacion) {
        this.idpelicula = idpelicula;
        this.nombre = nombre;
        this.autor = autor;
        this.genero = genero;
        this.duracion = duracion;
        this.precio = precio;
        this.iva = iva;
        this.nota = nota;
        this.FechaPublicacion = FechaPublicacion;
    }

    public String getIdpelicula() {
        return idpelicula;
    }

    public void setIdpelicula(String idpelicula) {
        this.idpelicula = idpelicula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getIva() {
        return iva;
    }

    public void setIva(int iva) {
        this.iva = iva;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    public Date getFechaPublicacion() {
        return FechaPublicacion;
    }

    public void setFechaPublicacion(Date FechaPublicacion) {
        this.FechaPublicacion = FechaPublicacion;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "idpelicula=" + idpelicula + ", nombre=" + nombre + ", autor=" + autor + ", genero=" + genero + ", duracion=" + duracion + ", precio=" + precio + ", iva=" + iva + ", nota=" + nota + ", FechaPublicacion=" + FechaPublicacion + '}';
    }
             
             
}
