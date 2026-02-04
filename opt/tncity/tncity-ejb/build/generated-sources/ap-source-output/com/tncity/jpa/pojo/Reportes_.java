package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Usuario;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Reportes.class)
public class Reportes_ { 

    public static volatile SingularAttribute<Reportes, Date> createdAt;
    public static volatile SingularAttribute<Reportes, String> nombrevisual;
    public static volatile SingularAttribute<Reportes, Boolean> estado;
    public static volatile SingularAttribute<Reportes, Integer> idreporte;
    public static volatile SingularAttribute<Reportes, String> imagen;
    public static volatile SingularAttribute<Reportes, String> nombre;
    public static volatile SingularAttribute<Reportes, String> url;
    public static volatile SingularAttribute<Reportes, Usuario> idusuario;

}