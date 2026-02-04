package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Perfil;
import com.tncity.jpa.pojo.Usuario;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(PerfilHasUsuario.class)
public class PerfilHasUsuario_ { 

    public static volatile SingularAttribute<PerfilHasUsuario, String> idpu;
    public static volatile SingularAttribute<PerfilHasUsuario, Perfil> idperfil;
    public static volatile SingularAttribute<PerfilHasUsuario, Usuario> idusuario;

}