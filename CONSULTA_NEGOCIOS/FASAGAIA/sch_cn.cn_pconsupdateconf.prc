--
-- CN_PCONSUPDATECONF  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   LOG_CONSULTAS_HV_CLIENTES (Synonym)
--
CREATE OR REPLACE PROCEDURE         CN_PConsUpdateConf (
  p_observaciones_init IN VARCHAR2,
  p_tipoCons_init IN VARCHAR2,
  p_temaCons_init IN VARCHAR2,
  p_numeroConsulta_init IN VARCHAR2,
  p_usuarioMayuscula_init IN VARCHAR2
) AS BEGIN
  UPDATE
    log_consultas_hv_clientes
  SET
    observaciones = p_observaciones_init,
    tipo_consulta = p_tipoCons_init,
    tema_consulta = p_temaCons_init
  WHERE
    num_consulta = p_numeroConsulta_init
    AND usuario = p_usuarioMayuscula_init;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsUpdateConf;
/


GRANT EXECUTE ON CN_PCONSUPDATECONF TO RL_GRIFUS_CONS
/

GRANT EXECUTE ON CN_PCONSUPDATECONF TO RL_SCRIPTA
/

