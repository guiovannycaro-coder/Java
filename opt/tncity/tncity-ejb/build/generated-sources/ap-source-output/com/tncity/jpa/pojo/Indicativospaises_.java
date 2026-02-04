package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Ciudad;
import com.tncity.jpa.pojo.Departamentoestado;
import com.tncity.jpa.pojo.Pais;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Indicativospaises.class)
public class Indicativospaises_ { 

    public static volatile SingularAttribute<Indicativospaises, String> codindicativo;
    public static volatile SingularAttribute<Indicativospaises, Integer> codarea;
    public static volatile SingularAttribute<Indicativospaises, Pais> idpais;
    public static volatile SingularAttribute<Indicativospaises, Integer> idindicativo;
    public static volatile SingularAttribute<Indicativospaises, Ciudad> idciudad;
    public static volatile SingularAttribute<Indicativospaises, Departamentoestado> iddepartamento;

}