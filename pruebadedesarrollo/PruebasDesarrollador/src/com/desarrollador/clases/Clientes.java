package com.desarrollador.clases;
/**
 *
 * @author GCARO
 */
import com.desarrollador.util.Utilidades;
import java.util.Date;

public class Clientes {

    private String idcliente;
    private int IdTipo;
    private String Nombres;
    private String Apellidos;
    private String Direccion;
    private String Telefono;
    private int IdCiudad;
    private Date FechaNacimiento;
    private Date FechaIngreso;

    public Clientes(String idcliente, int IdTipo, String Nombres, String Apellidos,
            String Direccion, String Telefono, int IdCiudad, Date FechaNacimiento, Date FechaIngreso) {
        this.idcliente = idcliente;
        this.IdTipo = IdTipo;
        this.Nombres = Nombres;
        this.Apellidos = Apellidos;
        this.Direccion = Direccion;
        this.Telefono = Telefono;
        this.IdCiudad = IdCiudad;
        this.FechaNacimiento = FechaNacimiento;
        this.FechaIngreso = FechaIngreso;
    }

    public String getIdcliente() {
        return idcliente;
    }

    public void setIdcliente(String idcliente) {
        this.idcliente = idcliente;
    }

    public int getIdTipo() {
        return IdTipo;
    }

    public void setIdTipo(int IdTipo) {
        this.IdTipo = IdTipo;
    }

    public String getNombres() {
        return Nombres;
    }

    public void setNombres(String Nombres) {
        this.Nombres = Nombres;
    }

    public String getApellidos() {
        return Apellidos;
    }

    public void setApellidos(String Apellidos) {
        this.Apellidos = Apellidos;
    }

    public String getDireccion() {
        return Direccion;
    }

    public void setDireccion(String Direccion) {
        this.Direccion = Direccion;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public int getIdCiudad() {
        return IdCiudad;
    }

    public void setIdCiudad(int IdCiudad) {
        this.IdCiudad = IdCiudad;
    }

    public Date getFechaNacimiento() {
        return FechaNacimiento;
    }

    public void setFechaNacimiento(Date FechaNacimiento) {
        this.FechaNacimiento = FechaNacimiento;
    }

    public Date getFechaIngreso() {
        return FechaIngreso;
    }

    public void setFechaIngreso(Date FechaIngreso) {
        this.FechaIngreso = FechaIngreso;
    }

    @Override
    public String toString() {
        return idcliente + "|" + IdTipo + "|" + Nombres + "|" + Apellidos + "|"
                + Direccion + "|" + Telefono + "|" + IdCiudad + "|" + Utilidades.formatodate(FechaNacimiento)
                + "|" + Utilidades.formatodate(FechaIngreso);
    }

}
