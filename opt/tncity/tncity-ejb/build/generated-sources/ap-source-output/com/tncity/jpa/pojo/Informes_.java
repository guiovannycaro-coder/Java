package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Persona;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Informes.class)
public class Informes_ { 

    public static volatile SingularAttribute<Informes, Boolean> isFinalisado;
    public static volatile SingularAttribute<Informes, String> pdf;
    public static volatile SingularAttribute<Informes, Date> fechaInicio;
    public static volatile SingularAttribute<Informes, String> log;
    public static volatile SingularAttribute<Informes, String> exel;
    public static volatile SingularAttribute<Informes, Persona> idpersona;
    public static volatile SingularAttribute<Informes, String> titulo;
    public static volatile SingularAttribute<Informes, Integer> codinforme;
    public static volatile SingularAttribute<Informes, Integer> idinforme;
    public static volatile SingularAttribute<Informes, Date> fechaFin;
    public static volatile SingularAttribute<Informes, Boolean> isCancelado;

}