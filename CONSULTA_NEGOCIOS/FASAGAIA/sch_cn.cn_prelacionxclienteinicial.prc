--
-- CN_PRELACIONXCLIENTEINICIAL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CL_PERSONAS (Synonym)
--
CREATE OR REPLACE PROCEDURE         CN_PRelacionXClienteInicial (
    p_cedula_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR
    SELECT
        c_ident,
        (
            c_nombres || ' ' || c_apellido1 || ' ' || c_apellido2
        ) nombre,
        c_digchequeo,
        n_codper
    FROM
        cl_personas
    WHERE
        C_IDENT = p_cedula_init;
    EXCEPTION
        WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PRelacionXClienteInicial;
/


GRANT EXECUTE ON CN_PRELACIONXCLIENTEINICIAL TO RL_GRIFUS_CONS
/

GRANT EXECUTE ON CN_PRELACIONXCLIENTEINICIAL TO RL_SCRIPTA
/

