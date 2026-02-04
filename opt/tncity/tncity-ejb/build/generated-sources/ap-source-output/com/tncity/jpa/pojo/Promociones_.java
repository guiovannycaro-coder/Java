package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Promocion;
import com.tncity.jpa.pojo.Recaudopromo;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Promociones.class)
public class Promociones_ { 

    public static volatile SingularAttribute<Promociones, Date> fechaInicial;
    public static volatile SingularAttribute<Promociones, Boolean> estado;
    public static volatile SingularAttribute<Promociones, Boolean> siete;
    public static volatile SingularAttribute<Promociones, String> valoraplica;
    public static volatile SingularAttribute<Promociones, String> valorPromocion;
    public static volatile SingularAttribute<Promociones, Date> fechaFinal;
    public static volatile SingularAttribute<Promociones, Boolean> ocho;
    public static volatile SingularAttribute<Promociones, Boolean> dos;
    public static volatile SingularAttribute<Promociones, Boolean> seis;
    public static volatile SingularAttribute<Promociones, Boolean> nueve;
    public static volatile CollectionAttribute<Promociones, Recaudopromo> recaudopromoCollection;
    public static volatile SingularAttribute<Promociones, String> aplicadesde;
    public static volatile SingularAttribute<Promociones, Promocion> idpromocion;
    public static volatile SingularAttribute<Promociones, Boolean> cuatro;
    public static volatile SingularAttribute<Promociones, Boolean> cinco;
    public static volatile SingularAttribute<Promociones, Boolean> cero;
    public static volatile SingularAttribute<Promociones, Integer> idpromociones;
    public static volatile SingularAttribute<Promociones, Boolean> uno;
    public static volatile SingularAttribute<Promociones, Boolean> tres;
    public static volatile SingularAttribute<Promociones, String> tipoValor;
    public static volatile SingularAttribute<Promociones, String> observacion;
    public static volatile SingularAttribute<Promociones, String> tipoAplicadesde;

}