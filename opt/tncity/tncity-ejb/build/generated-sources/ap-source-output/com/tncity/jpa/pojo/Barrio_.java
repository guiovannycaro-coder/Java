package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Localidad;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Barrio.class)
public class Barrio_ { 

    public static volatile SingularAttribute<Barrio, Integer> idbarrio;
    public static volatile SingularAttribute<Barrio, Double> latitud;
    public static volatile SingularAttribute<Barrio, Double> longitud;
    public static volatile SingularAttribute<Barrio, String> observaciones;
    public static volatile SingularAttribute<Barrio, String> codoficial;
    public static volatile SingularAttribute<Barrio, String> nombre;
    public static volatile SingularAttribute<Barrio, Localidad> idlocalidad;

}