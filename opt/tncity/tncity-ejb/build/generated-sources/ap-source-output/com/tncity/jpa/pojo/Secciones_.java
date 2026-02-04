package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Moduloxseccionxsubseccion;
import com.tncity.jpa.pojo.Permisos;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Secciones.class)
public class Secciones_ { 

    public static volatile SingularAttribute<Secciones, String> nombrevisual;
    public static volatile SingularAttribute<Secciones, Boolean> estado;
    public static volatile SingularAttribute<Secciones, Integer> idseccion;
    public static volatile CollectionAttribute<Secciones, Permisos> permisosCollection;
    public static volatile SingularAttribute<Secciones, String> nombre;
    public static volatile CollectionAttribute<Secciones, Moduloxseccionxsubseccion> moduloxseccionxsubseccionCollection;

}