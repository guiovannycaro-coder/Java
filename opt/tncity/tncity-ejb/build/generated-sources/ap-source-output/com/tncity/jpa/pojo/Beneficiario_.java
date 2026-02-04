package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Usuario;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Beneficiario.class)
public class Beneficiario_ { 

    public static volatile SingularAttribute<Beneficiario, String> td;
    public static volatile CollectionAttribute<Beneficiario, Recaudo> recaudoCollection;
    public static volatile SingularAttribute<Beneficiario, String> pin;
    public static volatile SingularAttribute<Beneficiario, Persona> idpersona;
    public static volatile SingularAttribute<Beneficiario, String> nombresApellidos;
    public static volatile SingularAttribute<Beneficiario, Usuario> idusuarioUpdated;
    public static volatile SingularAttribute<Beneficiario, Long> idbeneficiario;
    public static volatile SingularAttribute<Beneficiario, Date> updatedAt;

}