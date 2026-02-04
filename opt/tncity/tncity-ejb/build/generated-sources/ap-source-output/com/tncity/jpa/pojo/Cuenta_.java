package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Cuentamovimiento;
import com.tncity.jpa.pojo.Pasarelapago;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Cuenta.class)
public class Cuenta_ { 

    public static volatile SingularAttribute<Cuenta, Boolean> isActiva;
    public static volatile SingularAttribute<Cuenta, Pasarelapago> idpasarela;
    public static volatile CollectionAttribute<Cuenta, Cuentamovimiento> cuentamovimientoCollection;
    public static volatile SingularAttribute<Cuenta, Integer> idcuenta;
    public static volatile SingularAttribute<Cuenta, Double> valSaldo;
    public static volatile SingularAttribute<Cuenta, Double> valEntradas;
    public static volatile SingularAttribute<Cuenta, Double> valcomision;
    public static volatile SingularAttribute<Cuenta, Benefactor> idbenefactor;
    public static volatile SingularAttribute<Cuenta, Double> valSalidas;

}