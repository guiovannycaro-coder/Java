--
-- CN_PRELACIONXCLIENTEFINAL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   GEUSUARIO (Synonym)
--   CL_NEGOCIO_COMPLE (Synonym)
--   CL_NEGOCIOS (Synonym)
--
CREATE OR REPLACE PROCEDURE         CN_PRelacionXClienteFinal (
    p_codigo_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR
    SELECT
        A .c_codigo,
        A .c_nombre,
        C .c_nombre director_operativo,
        A .c_comercial comercial,
        d.c_nombre auxiliar,
        e.c_nombre Asistente,
        f.c_nombre director_Grifus_Java,
        g.c_nombre director_cont_Java,
        codigo_empresa_sifi cod_sifi
    FROM
        cl_negocios A,
        cl_negocio_comple b,
        geusuario C,
        geusuario d,
        geusuario e,
        geusuario f,
        geusuario g
    WHERE
        A .c_codigo = p_codigo_init
        AND A .n_codnegocio = b.n_codnegocio (+)
        AND C .us_login(+) = A .c_director_operativo
        AND d.us_login(+) = A .c_auxiliar
        AND e.us_login(+) = A .c_rolcargue
        AND f.us_nroident(+) = director_gestion
        AND g.us_nroident(+) = director_contable
        AND A .c_cod_tiponegocio = 1;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PRelacionXClienteFinal;
/


GRANT EXECUTE ON CN_PRELACIONXCLIENTEFINAL TO RL_GRIFUS_CONS
/

GRANT EXECUTE ON CN_PRELACIONXCLIENTEFINAL TO RL_SCRIPTA
/

