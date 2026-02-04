package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Cuenta;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Usuario;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Pasarelapago.class)
public class Pasarelapago_ { 

    public static volatile CollectionAttribute<Pasarelapago, Recaudo> recaudoCollection;
    public static volatile SingularAttribute<Pasarelapago, Integer> idpasarela;
    public static volatile SingularAttribute<Pasarelapago, Double> comision;
    public static volatile SingularAttribute<Pasarelapago, String> configXml;
    public static volatile SingularAttribute<Pasarelapago, Usuario> idusuarioUpdated;
    public static volatile SingularAttribute<Pasarelapago, String> nombre;
    public static volatile CollectionAttribute<Pasarelapago, Cuenta> cuentaCollection;
    public static volatile SingularAttribute<Pasarelapago, Date> updatedAt;

}