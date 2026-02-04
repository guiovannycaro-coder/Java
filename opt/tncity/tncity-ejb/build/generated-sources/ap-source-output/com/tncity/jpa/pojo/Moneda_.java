package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Pais;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Moneda.class)
public class Moneda_ { 

    public static volatile SingularAttribute<Moneda, String> simbolo;
    public static volatile SingularAttribute<Moneda, String> descripcion;
    public static volatile SingularAttribute<Moneda, Pais> idpais;
    public static volatile SingularAttribute<Moneda, String> numiso4217;
    public static volatile SingularAttribute<Moneda, String> codeiso4217;
    public static volatile SingularAttribute<Moneda, Integer> idmoneda;
    public static volatile SingularAttribute<Moneda, String> valortrm;

}