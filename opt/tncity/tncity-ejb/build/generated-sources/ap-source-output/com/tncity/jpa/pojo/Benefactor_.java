package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Cuenta;
import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Usuario;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Benefactor.class)
public class Benefactor_ { 

    public static volatile CollectionAttribute<Benefactor, Recaudo> recaudoCollection;
    public static volatile SingularAttribute<Benefactor, Boolean> isActivo;
    public static volatile SingularAttribute<Benefactor, Persona> idpersona;
    public static volatile SingularAttribute<Benefactor, Usuario> idusuarioUpdated;
    public static volatile SingularAttribute<Benefactor, Boolean> primerarecarga;
    public static volatile SingularAttribute<Benefactor, String> perfil;
    public static volatile SingularAttribute<Benefactor, String> constrasena;
    public static volatile SingularAttribute<Benefactor, Boolean> cuenta;
    public static volatile SingularAttribute<Benefactor, Boolean> isCambiarcontrasena;
    public static volatile SingularAttribute<Benefactor, Cuenta> cuenta1;
    public static volatile SingularAttribute<Benefactor, Long> idbenefactor;
    public static volatile SingularAttribute<Benefactor, Date> updatedAt;
    public static volatile SingularAttribute<Benefactor, String> username;

}