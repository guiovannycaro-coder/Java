package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Promociones;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Promocion.class)
public class Promocion_ { 

    public static volatile SingularAttribute<Promocion, Boolean> estado;
    public static volatile CollectionAttribute<Promocion, Promociones> promocionesCollection;
    public static volatile SingularAttribute<Promocion, Integer> idpromocion;
    public static volatile SingularAttribute<Promocion, String> nombre;
    public static volatile SingularAttribute<Promocion, String> observacion;

}