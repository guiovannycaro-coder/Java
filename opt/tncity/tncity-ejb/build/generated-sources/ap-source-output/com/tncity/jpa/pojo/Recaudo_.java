package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Benefactor;
import com.tncity.jpa.pojo.Beneficiario;
import com.tncity.jpa.pojo.Cuentamovimiento;
import com.tncity.jpa.pojo.Pasarelapago;
import com.tncity.jpa.pojo.Recaudopromo;
import com.tncity.jpa.pojo.Transacciones;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Recaudo.class)
public class Recaudo_ { 

    public static volatile SingularAttribute<Recaudo, String> tokenWtnpagos;
    public static volatile SingularAttribute<Recaudo, String> estado;
    public static volatile SingularAttribute<Recaudo, String> numtransaccion;
    public static volatile SingularAttribute<Recaudo, String> pasareladia;
    public static volatile CollectionAttribute<Recaudo, Transacciones> transaccionesCollection;
    public static volatile SingularAttribute<Recaudo, String> log;
    public static volatile SingularAttribute<Recaudo, String> establecimiento;
    public static volatile SingularAttribute<Recaudo, Double> valorcomision;
    public static volatile SingularAttribute<Recaudo, Pasarelapago> idpasarela;
    public static volatile SingularAttribute<Recaudo, Date> checkTelefoniaAt;
    public static volatile SingularAttribute<Recaudo, Double> valor;
    public static volatile SingularAttribute<Recaudo, String> codPago;
    public static volatile CollectionAttribute<Recaudo, Recaudopromo> recaudopromoCollection;
    public static volatile SingularAttribute<Recaudo, Beneficiario> idbeneficiario;
    public static volatile SingularAttribute<Recaudo, String> promo;
    public static volatile SingularAttribute<Recaudo, Date> createdAt;
    public static volatile SingularAttribute<Recaudo, String> telefonosms;
    public static volatile SingularAttribute<Recaudo, Long> idrecaudo;
    public static volatile SingularAttribute<Recaudo, Integer> valorpromocion;
    public static volatile SingularAttribute<Recaudo, String> ciudad;
    public static volatile CollectionAttribute<Recaudo, Cuentamovimiento> cuentamovimientoCollection;
    public static volatile SingularAttribute<Recaudo, String> observacionAdicional;
    public static volatile SingularAttribute<Recaudo, String> observacion;
    public static volatile SingularAttribute<Recaudo, Benefactor> idbenefactor;

}