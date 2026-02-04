package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Recaudo;
import com.tncity.jpa.pojo.Transmensajetexto;
import java.math.BigInteger;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Transacciones.class)
public class Transacciones_ { 

    public static volatile SingularAttribute<Transacciones, String> descripcion;
    public static volatile SingularAttribute<Transacciones, BigInteger> codigo;
    public static volatile SingularAttribute<Transacciones, String> codigoint;
    public static volatile SingularAttribute<Transacciones, String> codtransaccion;
    public static volatile SingularAttribute<Transacciones, String> mensajeerror;
    public static volatile SingularAttribute<Transacciones, String> formapago;
    public static volatile SingularAttribute<Transacciones, Long> idtransaccion;
    public static volatile SingularAttribute<Transacciones, String> fechapago;
    public static volatile SingularAttribute<Transacciones, Recaudo> idrecaudo;
    public static volatile SingularAttribute<Transacciones, String> referencia1;
    public static volatile CollectionAttribute<Transacciones, Transmensajetexto> transmensajetextoCollection;
    public static volatile SingularAttribute<Transacciones, String> numerorecibo;
    public static volatile SingularAttribute<Transacciones, String> franquicia;

}