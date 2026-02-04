package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Beneficiarionoexiste;
import com.tncity.jpa.pojo.Departamentoestado;
import com.tncity.jpa.pojo.Indicativospaises;
import com.tncity.jpa.pojo.Localidad;
import com.tncity.jpa.pojo.Persona;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Ciudad.class)
public class Ciudad_ { 

    public static volatile SingularAttribute<Ciudad, Double> latitud;
    public static volatile SingularAttribute<Ciudad, Double> longitud;
    public static volatile CollectionAttribute<Ciudad, Persona> personaCollection;
    public static volatile CollectionAttribute<Ciudad, Beneficiarionoexiste> beneficiarionoexisteCollection;
    public static volatile SingularAttribute<Ciudad, String> codpostal;
    public static volatile SingularAttribute<Ciudad, Integer> idciudad;
    public static volatile SingularAttribute<Ciudad, String> codoficial;
    public static volatile CollectionAttribute<Ciudad, Localidad> localidadCollection;
    public static volatile CollectionAttribute<Ciudad, Indicativospaises> indicativospaisesCollection;
    public static volatile SingularAttribute<Ciudad, Departamentoestado> iddepartamento;
    public static volatile SingularAttribute<Ciudad, String> nombre;

}