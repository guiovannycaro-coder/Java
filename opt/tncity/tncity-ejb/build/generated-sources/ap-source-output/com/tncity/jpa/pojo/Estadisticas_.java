package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Persona;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Estadisticas.class)
public class Estadisticas_ { 

    public static volatile SingularAttribute<Estadisticas, Boolean> isFinalisado;
    public static volatile SingularAttribute<Estadisticas, Integer> codestadistica;
    public static volatile SingularAttribute<Estadisticas, String> pdf;
    public static volatile SingularAttribute<Estadisticas, Date> fechaInicio;
    public static volatile SingularAttribute<Estadisticas, String> log;
    public static volatile SingularAttribute<Estadisticas, String> exel;
    public static volatile SingularAttribute<Estadisticas, Persona> idpersona;
    public static volatile SingularAttribute<Estadisticas, String> titulo;
    public static volatile SingularAttribute<Estadisticas, Date> fechaFin;
    public static volatile SingularAttribute<Estadisticas, Boolean> isCancelado;
    public static volatile SingularAttribute<Estadisticas, Integer> idestadistica;

}