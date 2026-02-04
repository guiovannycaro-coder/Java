package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Barrio;
import com.tncity.jpa.pojo.Ciudad;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Localidad.class)
public class Localidad_ { 

    public static volatile SingularAttribute<Localidad, Double> latitud;
    public static volatile SingularAttribute<Localidad, Double> longitud;
    public static volatile CollectionAttribute<Localidad, Barrio> barrioCollection;
    public static volatile SingularAttribute<Localidad, String> observaciones;
    public static volatile SingularAttribute<Localidad, String> codoficial;
    public static volatile SingularAttribute<Localidad, Ciudad> idciudad;
    public static volatile SingularAttribute<Localidad, String> nombre;
    public static volatile SingularAttribute<Localidad, Integer> idlocalidad;

}