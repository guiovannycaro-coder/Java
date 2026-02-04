package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Usuario;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Repoauditoria.class)
public class Repoauditoria_ { 

    public static volatile SingularAttribute<Repoauditoria, Date> createdAt;
    public static volatile SingularAttribute<Repoauditoria, String> nombrevisual;
    public static volatile SingularAttribute<Repoauditoria, Boolean> estado;
    public static volatile SingularAttribute<Repoauditoria, Integer> idrepoauditoria;
    public static volatile SingularAttribute<Repoauditoria, String> imagen;
    public static volatile SingularAttribute<Repoauditoria, String> nombre;
    public static volatile SingularAttribute<Repoauditoria, String> url;
    public static volatile SingularAttribute<Repoauditoria, Usuario> idusuario;

}