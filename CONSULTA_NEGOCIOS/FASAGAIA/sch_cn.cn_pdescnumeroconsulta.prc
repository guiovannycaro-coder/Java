--
-- CN_PDESCNUMEROCONSULTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   LOG_CONSULTAS_HV_CLIENTES (Synonym)
--
CREATE OR REPLACE PROCEDURE         CN_PDescNumeroConsulta (
  p_usuarioldap_init IN VARCHAR2,
  OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
  OPEN OUT_CURSOR FOR
  SELECT
    MAX(num_consulta) numConsulta,
    usuario
  FROM
    log_consultas_hv_clientes
  WHERE
    usuario = p_usuarioldap_init
  GROUP BY
    usuario;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PDescNumeroConsulta;
/


GRANT EXECUTE ON CN_PDESCNUMEROCONSULTA TO RL_GRIFUS_CONS
/

GRANT EXECUTE ON CN_PDESCNUMEROCONSULTA TO RL_SCRIPTA
/

