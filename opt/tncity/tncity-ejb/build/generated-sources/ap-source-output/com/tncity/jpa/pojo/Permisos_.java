package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Modulos;
import com.tncity.jpa.pojo.Perfil;
import com.tncity.jpa.pojo.Secciones;
import com.tncity.jpa.pojo.Subsecciones;
import com.tncity.jpa.pojo.Usuario;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Permisos.class)
public class Permisos_ { 

    public static volatile SingularAttribute<Permisos, Boolean> eliminacion;
    public static volatile SingularAttribute<Permisos, Modulos> idmodulo;
    public static volatile SingularAttribute<Permisos, Boolean> subseccion;
    public static volatile SingularAttribute<Permisos, Perfil> idperfil;
    public static volatile SingularAttribute<Permisos, Integer> idpermiso;
    public static volatile SingularAttribute<Permisos, Usuario> idusuario;
    public static volatile SingularAttribute<Permisos, Boolean> seccion;
    public static volatile SingularAttribute<Permisos, Subsecciones> idsubsecccion;
    public static volatile SingularAttribute<Permisos, Boolean> ingreso;
    public static volatile SingularAttribute<Permisos, Boolean> buscar;
    public static volatile SingularAttribute<Permisos, Secciones> idseccion;
    public static volatile SingularAttribute<Permisos, Boolean> consulta;
    public static volatile SingularAttribute<Permisos, Boolean> modulo;
    public static volatile SingularAttribute<Permisos, Boolean> edicion;

}