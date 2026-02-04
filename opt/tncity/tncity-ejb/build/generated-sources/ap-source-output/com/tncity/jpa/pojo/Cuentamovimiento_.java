package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Cuenta;
import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Usuario;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Cuentamovimiento.class)
public class Cuentamovimiento_ { 

    public static volatile SingularAttribute<Cuentamovimiento, String> tipo;
    public static volatile SingularAttribute<Cuentamovimiento, String> estado;
    public static volatile SingularAttribute<Cuentamovimiento, Long> idmovimiento;
    public static volatile SingularAttribute<Cuentamovimiento, Double> valor;
    public static volatile SingularAttribute<Cuentamovimiento, Usuario> idusuarioUpdated;
    public static volatile SingularAttribute<Cuentamovimiento, String> observacionesAnulacion;
    public static volatile SingularAttribute<Cuentamovimiento, Date> createdAt;
    public static volatile SingularAttribute<Cuentamovimiento, String> pathAdjunto;
    public static volatile SingularAttribute<Cuentamovimiento, Recaudo> idrecaudo;
    public static volatile SingularAttribute<Cuentamovimiento, String> observaciones;
    public static volatile SingularAttribute<Cuentamovimiento, Cuenta> idcuenta;
    public static volatile SingularAttribute<Cuentamovimiento, Date> updatedAt;
    public static volatile SingularAttribute<Cuentamovimiento, Usuario> idusuarioCreated;

}