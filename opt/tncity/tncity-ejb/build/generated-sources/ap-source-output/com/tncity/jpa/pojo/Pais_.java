package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Departamentoestado;
import com.tncity.jpa.pojo.Indicativospaises;
import com.tncity.jpa.pojo.Moneda;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Pais.class)
public class Pais_ { 

    public static volatile SingularAttribute<Pais, Double> latitud;
    public static volatile SingularAttribute<Pais, Double> longitud;
    public static volatile SingularAttribute<Pais, Integer> idpais;
    public static volatile CollectionAttribute<Pais, Moneda> monedaCollection;
    public static volatile SingularAttribute<Pais, String> codOficialIso;
    public static volatile SingularAttribute<Pais, String> codpostal;
    public static volatile SingularAttribute<Pais, String> iso2;
    public static volatile CollectionAttribute<Pais, Departamentoestado> departamentoestadoCollection;
    public static volatile CollectionAttribute<Pais, Indicativospaises> indicativospaisesCollection;
    public static volatile SingularAttribute<Pais, String> nombre;
    public static volatile SingularAttribute<Pais, String> iso3;

}