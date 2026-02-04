--
-- CN_PRELACIONXCLIENTEINTERMEDIO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CL_NEGOCIOS (Synonym)
--   CL_PERSONAS_NEGOCIOS (Synonym)
--
CREATE OR REPLACE PROCEDURE         CN_PRelacionXClienteIntermedio (
    p_codigoPersona_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR
    SELECT
        n.c_codigo,
        n.c_nombre,
        r.c_estado,
        DECODE(
            n_codvinculo,
            1,
            'Fideicomitente',
            13,
            'Beneficiario',
            191,
            'Deudor'
        ) TipoRelacion
    FROM
        cl_personas_negocios r,
        cl_negocios n
    WHERE
        r.n_codnegocio = n.n_codnegocio
        AND r.c_estado = 'V'
        AND r.n_codper = p_codigoPersona_init
    GROUP BY
        n.c_codigo,
        n.c_nombre,
        r.c_estado,
        r.n_codvinculo
    ORDER BY
        TipoRelacion;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PRelacionXClienteIntermedio;
/


GRANT EXECUTE ON CN_PRELACIONXCLIENTEINTERMEDIO TO RL_GRIFUS_CONS
/

GRANT EXECUTE ON CN_PRELACIONXCLIENTEINTERMEDIO TO RL_SCRIPTA
/

