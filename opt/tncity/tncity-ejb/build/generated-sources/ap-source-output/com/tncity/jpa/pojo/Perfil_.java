package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.PerfilFuncionalidad;
import com.tncity.jpa.pojo.PerfilHasUsuario;
import com.tncity.jpa.pojo.Permisos;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Perfil.class)
public class Perfil_ { 

    public static volatile CollectionAttribute<Perfil, PerfilFuncionalidad> perfilFuncionalidadCollection;
    public static volatile CollectionAttribute<Perfil, PerfilHasUsuario> perfilHasUsuarioCollection;
    public static volatile SingularAttribute<Perfil, String> observaciones;
    public static volatile SingularAttribute<Perfil, Integer> idperfil;
    public static volatile CollectionAttribute<Perfil, Permisos> permisosCollection;
    public static volatile SingularAttribute<Perfil, String> nombre;

}