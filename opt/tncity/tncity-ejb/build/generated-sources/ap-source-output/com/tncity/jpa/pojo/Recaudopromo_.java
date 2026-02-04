package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Promociones;
import com.tncity.jpa.pojo.Recaudo;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Recaudopromo.class)
public class Recaudopromo_ { 

    public static volatile SingularAttribute<Recaudopromo, Date> promocionFinicial;
    public static volatile SingularAttribute<Recaudopromo, Recaudo> idrecaudo;
    public static volatile SingularAttribute<Recaudopromo, Integer> idrecpromocion;
    public static volatile SingularAttribute<Recaudopromo, Promociones> idpromociones;
    public static volatile SingularAttribute<Recaudopromo, Date> promocionFfinal;

}