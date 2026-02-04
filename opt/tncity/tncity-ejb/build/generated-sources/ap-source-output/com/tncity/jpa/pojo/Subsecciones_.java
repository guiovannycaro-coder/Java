package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Moduloxseccionxsubseccion;
import com.tncity.jpa.pojo.Permisos;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Subsecciones.class)
public class Subsecciones_ { 

    public static volatile SingularAttribute<Subsecciones, String> nombrevisual;
    public static volatile SingularAttribute<Subsecciones, Boolean> estado;
    public static volatile SingularAttribute<Subsecciones, Integer> idsubseccion;
    public static volatile SingularAttribute<Subsecciones, String> imagen;
    public static volatile CollectionAttribute<Subsecciones, Permisos> permisosCollection;
    public static volatile SingularAttribute<Subsecciones, String> nombre;
    public static volatile SingularAttribute<Subsecciones, String> url;
    public static volatile CollectionAttribute<Subsecciones, Moduloxseccionxsubseccion> moduloxseccionxsubseccionCollection;

}