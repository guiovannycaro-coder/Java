/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tncity.jpa.pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Audisoft
 */
@Entity
@Table(name = "vista_recargas_webservices")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "VistaRecargasWebservices.findAll", query = "SELECT v FROM VistaRecargasWebservices v")
    , @NamedQuery(name = "VistaRecargasWebservices.findByIdvista", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.idvista = :idvista")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNombres", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.nombres = :nombres")
    , @NamedQuery(name = "VistaRecargasWebservices.findByApellidos", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.apellidos = :apellidos")
    , @NamedQuery(name = "VistaRecargasWebservices.findByTipoDocumento", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.tipoDocumento = :tipoDocumento")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNumeroDocumento", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.numeroDocumento = :numeroDocumento")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNumTelefono", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.numTelefono = :numTelefono")
    , @NamedQuery(name = "VistaRecargasWebservices.findByEmail", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.email = :email")
    , @NamedQuery(name = "VistaRecargasWebservices.findByDireccion", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.direccion = :direccion")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCiudadFamiliar", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.ciudadFamiliar = :ciudadFamiliar")
    , @NamedQuery(name = "VistaRecargasWebservices.findByDepartamentoFamiliar", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.departamentoFamiliar = :departamentoFamiliar")
    , @NamedQuery(name = "VistaRecargasWebservices.findByPaisFamiliar", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.paisFamiliar = :paisFamiliar")
    , @NamedQuery(name = "VistaRecargasWebservices.findByTipodocumentoPpl", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.tipodocumentoPpl = :tipodocumentoPpl")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNumeroDocumentoPpl", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.numeroDocumentoPpl = :numeroDocumentoPpl")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNombrePpl", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.nombrePpl = :nombrePpl")
    , @NamedQuery(name = "VistaRecargasWebservices.findByIdrecaudo", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.idrecaudo = :idrecaudo")
    , @NamedQuery(name = "VistaRecargasWebservices.findByValor", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.valor = :valor")
    , @NamedQuery(name = "VistaRecargasWebservices.findByEstado", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.estado = :estado")
    , @NamedQuery(name = "VistaRecargasWebservices.findByLog", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.log = :log")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCreatedAt", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.createdAt = :createdAt")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCheckTelefoniaAt", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.checkTelefoniaAt = :checkTelefoniaAt")
    , @NamedQuery(name = "VistaRecargasWebservices.findByEstablecimiento", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.establecimiento = :establecimiento")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCodPago", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.codPago = :codPago")
    , @NamedQuery(name = "VistaRecargasWebservices.findByTelefonosms", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.telefonosms = :telefonosms")
    , @NamedQuery(name = "VistaRecargasWebservices.findByObservacion", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.observacion = :observacion")
    , @NamedQuery(name = "VistaRecargasWebservices.findByObservacionAdicional", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.observacionAdicional = :observacionAdicional")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCiudadPpl", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.ciudadPpl = :ciudadPpl")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNombrePasarela", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.nombrePasarela = :nombrePasarela")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCodtransaccion", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.codtransaccion = :codtransaccion")
    , @NamedQuery(name = "VistaRecargasWebservices.findByFormapago", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.formapago = :formapago")
    , @NamedQuery(name = "VistaRecargasWebservices.findByFranquicia", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.franquicia = :franquicia")
    , @NamedQuery(name = "VistaRecargasWebservices.findByDescripcion", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.descripcion = :descripcion")
    , @NamedQuery(name = "VistaRecargasWebservices.findByReferencia1", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.referencia1 = :referencia1")
    , @NamedQuery(name = "VistaRecargasWebservices.findByFechapago", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.fechapago = :fechapago")
    , @NamedQuery(name = "VistaRecargasWebservices.findByNumerorecibo", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.numerorecibo = :numerorecibo")
    , @NamedQuery(name = "VistaRecargasWebservices.findByCodigo", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.codigo = :codigo")
    , @NamedQuery(name = "VistaRecargasWebservices.findByMensajeerror", query = "SELECT v FROM VistaRecargasWebservices v WHERE v.mensajeerror = :mensajeerror")})
public class VistaRecargasWebservices implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "idvista")
    private BigInteger idvista;
    @Size(max = 2147483647)
    @Column(name = "nombres")
    private String nombres;
    @Size(max = 2147483647)
    @Column(name = "apellidos")
    private String apellidos;
    @Size(max = 2147483647)
    @Column(name = "tipo_documento")
    private String tipoDocumento;
    @Column(name = "numero_documento")
    private BigInteger numeroDocumento;
    @Column(name = "num_telefono")
    private Long numTelefono;
    // @Pattern(regexp="[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?", message="Invalid email")//if the field contains email address consider using this annotation to enforce field validation
    @Size(max = 2147483647)
    @Column(name = "email")
    private String email;
    @Size(max = 2147483647)
    @Column(name = "direccion")
    private String direccion;
    @Size(max = 2147483647)
    @Column(name = "ciudad_familiar")
    private String ciudadFamiliar;
    @Size(max = 2147483647)
    @Column(name = "departamento_familiar")
    private String departamentoFamiliar;
    @Size(max = 2147483647)
    @Column(name = "pais_familiar")
    private String paisFamiliar;
    @Size(max = 2147483647)
    @Column(name = "tipodocumento_ppl")
    private String tipodocumentoPpl;
    @Size(max = 2147483647)
    @Column(name = "numero_documento_ppl")
    private String numeroDocumentoPpl;
    @Size(max = 2147483647)
    @Column(name = "nombre_ppl")
    private String nombrePpl;
    @Column(name = "idrecaudo")
    private BigInteger idrecaudo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "valor")
    private Double valor;
    @Size(max = 2147483647)
    @Column(name = "estado")
    private String estado;
    @Size(max = 2147483647)
    @Column(name = "log")
    private String log;
    @Column(name = "created_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdAt;
    @Column(name = "check_telefonia_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date checkTelefoniaAt;
    @Size(max = 2147483647)
    @Column(name = "establecimiento")
    private String establecimiento;
    @Size(max = 2147483647)
    @Column(name = "cod_pago")
    private String codPago;
    @Size(max = 2147483647)
    @Column(name = "telefonosms")
    private String telefonosms;
    @Size(max = 2147483647)
    @Column(name = "observacion")
    private String observacion;
    @Size(max = 2147483647)
    @Column(name = "observacion_adicional")
    private String observacionAdicional;
    @Size(max = 2147483647)
    @Column(name = "ciudad_ppl")
    private String ciudadPpl;
    @Size(max = 2147483647)
    @Column(name = "nombre_pasarela")
    private String nombrePasarela;
    @Size(max = 2147483647)
    @Column(name = "codtransaccion")
    private String codtransaccion;
    @Size(max = 2147483647)
    @Column(name = "formapago")
    private String formapago;
    @Size(max = 2147483647)
    @Column(name = "franquicia")
    private String franquicia;
    @Size(max = 2147483647)
    @Column(name = "descripcion")
    private String descripcion;
    @Size(max = 2147483647)
    @Column(name = "referencia1")
    private String referencia1;
    @Size(max = 2147483647)
    @Column(name = "fechapago")
    private String fechapago;
    @Size(max = 2147483647)
    @Column(name = "numerorecibo")
    private String numerorecibo;
    @Column(name = "codigo")
    private BigInteger codigo;
    @Size(max = 2147483647)
    @Column(name = "mensajeerror")
    private String mensajeerror;

    public VistaRecargasWebservices() {
    }

    public BigInteger getIdvista() {
        return idvista;
    }

    public void setIdvista(BigInteger idvista) {
        this.idvista = idvista;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public BigInteger getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(BigInteger numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public Long getNumTelefono() {
        return numTelefono;
    }

    public void setNumTelefono(Long numTelefono) {
        this.numTelefono = numTelefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudadFamiliar() {
        return ciudadFamiliar;
    }

    public void setCiudadFamiliar(String ciudadFamiliar) {
        this.ciudadFamiliar = ciudadFamiliar;
    }

    public String getDepartamentoFamiliar() {
        return departamentoFamiliar;
    }

    public void setDepartamentoFamiliar(String departamentoFamiliar) {
        this.departamentoFamiliar = departamentoFamiliar;
    }

    public String getPaisFamiliar() {
        return paisFamiliar;
    }

    public void setPaisFamiliar(String paisFamiliar) {
        this.paisFamiliar = paisFamiliar;
    }

    public String getTipodocumentoPpl() {
        return tipodocumentoPpl;
    }

    public void setTipodocumentoPpl(String tipodocumentoPpl) {
        this.tipodocumentoPpl = tipodocumentoPpl;
    }

    public String getNumeroDocumentoPpl() {
        return numeroDocumentoPpl;
    }

    public void setNumeroDocumentoPpl(String numeroDocumentoPpl) {
        this.numeroDocumentoPpl = numeroDocumentoPpl;
    }

    public String getNombrePpl() {
        return nombrePpl;
    }

    public void setNombrePpl(String nombrePpl) {
        this.nombrePpl = nombrePpl;
    }

    public BigInteger getIdrecaudo() {
        return idrecaudo;
    }

    public void setIdrecaudo(BigInteger idrecaudo) {
        this.idrecaudo = idrecaudo;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getLog() {
        return log;
    }

    public void setLog(String log) {
        this.log = log;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getCheckTelefoniaAt() {
        return checkTelefoniaAt;
    }

    public void setCheckTelefoniaAt(Date checkTelefoniaAt) {
        this.checkTelefoniaAt = checkTelefoniaAt;
    }

    public String getEstablecimiento() {
        return establecimiento;
    }

    public void setEstablecimiento(String establecimiento) {
        this.establecimiento = establecimiento;
    }

    public String getCodPago() {
        return codPago;
    }

    public void setCodPago(String codPago) {
        this.codPago = codPago;
    }

    public String getTelefonosms() {
        return telefonosms;
    }

    public void setTelefonosms(String telefonosms) {
        this.telefonosms = telefonosms;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
    }

    public String getCiudadPpl() {
        return ciudadPpl;
    }

    public void setCiudadPpl(String ciudadPpl) {
        this.ciudadPpl = ciudadPpl;
    }

    public String getNombrePasarela() {
        return nombrePasarela;
    }

    public void setNombrePasarela(String nombrePasarela) {
        this.nombrePasarela = nombrePasarela;
    }

    public String getCodtransaccion() {
        return codtransaccion;
    }

    public void setCodtransaccion(String codtransaccion) {
        this.codtransaccion = codtransaccion;
    }

    public String getFormapago() {
        return formapago;
    }

    public void setFormapago(String formapago) {
        this.formapago = formapago;
    }

    public String getFranquicia() {
        return franquicia;
    }

    public void setFranquicia(String franquicia) {
        this.franquicia = franquicia;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getReferencia1() {
        return referencia1;
    }

    public void setReferencia1(String referencia1) {
        this.referencia1 = referencia1;
    }

    public String getFechapago() {
        return fechapago;
    }

    public void setFechapago(String fechapago) {
        this.fechapago = fechapago;
    }

    public String getNumerorecibo() {
        return numerorecibo;
    }

    public void setNumerorecibo(String numerorecibo) {
        this.numerorecibo = numerorecibo;
    }

    public BigInteger getCodigo() {
        return codigo;
    }

    public void setCodigo(BigInteger codigo) {
        this.codigo = codigo;
    }

    public String getMensajeerror() {
        return mensajeerror;
    }

    public void setMensajeerror(String mensajeerror) {
        this.mensajeerror = mensajeerror;
    }
    
}
