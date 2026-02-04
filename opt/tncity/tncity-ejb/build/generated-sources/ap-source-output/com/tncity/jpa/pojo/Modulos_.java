package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Moduloxseccionxsubseccion;
import com.tncity.jpa.pojo.Permisos;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Modulos.class)
public class Modulos_ { 

    public static volatile SingularAttribute<Modulos, String> nombrevisual;
    public static volatile SingularAttribute<Modulos, Boolean> estado;
    public static volatile SingularAttribute<Modulos, Integer> idmodulo;
    public static volatile SingularAttribute<Modulos, String> imagen;
    public static volatile CollectionAttribute<Modulos, Permisos> permisosCollection;
    public static volatile SingularAttribute<Modulos, String> nombre;
    public static volatile SingularAttribute<Modulos, String> url;
    public static volatile CollectionAttribute<Modulos, Moduloxseccionxsubseccion> moduloxseccionxsubseccionCollection;

}