package com.tncity.jpa.pojo;

import com.tncity.jpa.pojo.Ciudad;
import com.tncity.jpa.pojo.Indicativospaises;
import com.tncity.jpa.pojo.Pais;
import javax.annotation.Generated;
import javax.persistence.metamodel.CollectionAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2021-04-12T21:48:10")
@StaticMetamodel(Departamentoestado.class)
public class Departamentoestado_ { 

    public static volatile SingularAttribute<Departamentoestado, Double> latitud;
    public static volatile SingularAttribute<Departamentoestado, Double> longitud;
    public static volatile SingularAttribute<Departamentoestado, Pais> idpais;
    public static volatile CollectionAttribute<Departamentoestado, Ciudad> ciudadCollection;
    public static volatile SingularAttribute<Departamentoestado, String> codoficial;
    public static volatile SingularAttribute<Departamentoestado, Integer> iddepartamento;
    public static volatile CollectionAttribute<Departamentoestado, Indicativospaises> indicativospaisesCollection;
    public static volatile SingularAttribute<Departamentoestado, String> nombre;

}