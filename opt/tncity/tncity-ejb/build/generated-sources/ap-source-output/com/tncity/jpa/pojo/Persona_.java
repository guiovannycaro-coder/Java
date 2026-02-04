package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Beneficiarionoexiste;
import com.tncity.jpa.pojo.Ciudad;
import com.tncity.jpa.pojo.Estadisticas;
import com.tncity.jpa.pojo.Informes;
import com.tncity.jpa.pojo.Usuario;
import java.math.BigInteger;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Persona.class)
public class Persona_ { 

    public static volatile SingularAttribute<Persona, String> apellidos;
    public static volatile SingularAttribute<Persona, Long> numTelefono;
    public static volatile CollectionAttribute<Persona, Estadisticas> estadisticasCollection;
    public static volatile SingularAttribute<Persona, Long> idpersona;
    public static volatile CollectionAttribute<Persona, Beneficiarionoexiste> beneficiarionoexisteCollection;
    public static volatile SingularAttribute<Persona, String> direccion;
    public static volatile CollectionAttribute<Persona, Beneficiario> beneficiarioCollection;
    public static volatile SingularAttribute<Persona, String> imagen;
    public static volatile CollectionAttribute<Persona, Informes> informesCollection;
    public static volatile SingularAttribute<Persona, Usuario> idusuarioUpdated;
    public static volatile SingularAttribute<Persona, Ciudad> idciudad;
    public static volatile CollectionAttribute<Persona, Benefactor> benefactorCollection;
    public static volatile SingularAttribute<Persona, Long> numTelefono2;
    public static volatile SingularAttribute<Persona, String> nombres;
    public static volatile SingularAttribute<Persona, Date> createdAt;
    public static volatile SingularAttribute<Persona, BigInteger> numdocumento;
    public static volatile SingularAttribute<Persona, Usuario> usuario;
    public static volatile SingularAttribute<Persona, String> email;
    public static volatile SingularAttribute<Persona, String> tipodocumento;
    public static volatile SingularAttribute<Persona, Date> updatedAt;
    public static volatile SingularAttribute<Persona, Usuario> idusuarioCreated;

}