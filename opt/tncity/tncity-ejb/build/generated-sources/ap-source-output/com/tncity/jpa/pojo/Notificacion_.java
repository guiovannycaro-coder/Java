package com.tncity.jpa.pojo;

import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Notificacion.class)
public class Notificacion_ { 

    public static volatile SingularAttribute<Notificacion, Date> createdAt;
    public static volatile SingularAttribute<Notificacion, String> tipo;
    public static volatile SingularAttribute<Notificacion, String> emailAsunto;
    public static volatile SingularAttribute<Notificacion, Long> smsNumcel;
    public static volatile SingularAttribute<Notificacion, Integer> configId;
    public static volatile SingularAttribute<Notificacion, String> smsContent;
    public static volatile SingularAttribute<Notificacion, String> emailContenido;
    public static volatile SingularAttribute<Notificacion, Long> idnotificacion;
    public static volatile SingularAttribute<Notificacion, String> email;

}