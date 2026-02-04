package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Beneficiarionoexiste;
import com.tncity.jpa.pojo.Configuracion;
import com.tncity.jpa.pojo.Cuentamovimiento;
import com.tncity.jpa.pojo.Pasarelapago;
import com.tncity.jpa.pojo.PerfilHasUsuario;
import com.tncity.jpa.pojo.Permisos;
import com.tncity.jpa.pojo.Persona;
import com.tncity.jpa.pojo.Repoauditoria;
import com.tncity.jpa.pojo.Reportes;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Usuario.class)
public class Usuario_ { 

    public static volatile CollectionAttribute<Usuario, Persona> personaCollection;
    public static volatile SingularAttribute<Usuario, Boolean> isActivo;
    public static volatile CollectionAttribute<Usuario, Configuracion> configuracionCollection;
    public static volatile CollectionAttribute<Usuario, PerfilHasUsuario> perfilHasUsuarioCollection;
    public static volatile CollectionAttribute<Usuario, Beneficiarionoexiste> beneficiarionoexisteCollection;
    public static volatile SingularAttribute<Usuario, Persona> idpersona;
    public static volatile CollectionAttribute<Usuario, Pasarelapago> pasarelapagoCollection;
    public static volatile CollectionAttribute<Usuario, Beneficiario> beneficiarioCollection;
    public static volatile CollectionAttribute<Usuario, Persona> personaCollection1;
    public static volatile CollectionAttribute<Usuario, Permisos> permisosCollection;
    public static volatile CollectionAttribute<Usuario, Benefactor> benefactorCollection;
    public static volatile CollectionAttribute<Usuario, Reportes> reportesCollection;
    public static volatile SingularAttribute<Usuario, Integer> idusuario;
    public static volatile CollectionAttribute<Usuario, Repoauditoria> repoauditoriaCollection;
    public static volatile CollectionAttribute<Usuario, Cuentamovimiento> cuentamovimientoCollection;
    public static volatile SingularAttribute<Usuario, String> contrasena;
    public static volatile SingularAttribute<Usuario, Boolean> isCambiarcontrasena;
    public static volatile CollectionAttribute<Usuario, Cuentamovimiento> cuentamovimientoCollection1;
    public static volatile SingularAttribute<Usuario, String> username;
    public static volatile SingularAttribute<Usuario, Date> updatedAt;

}