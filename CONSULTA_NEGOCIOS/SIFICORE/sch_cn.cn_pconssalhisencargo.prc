--
-- CN_PCONSSALHISENCARGO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPLAN (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConsSalHisEncargo (
    p_encargo_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
--
  --
  --
  -- Creado por : gml
  -- Fecha      : 23/08/2021
  -- Solicitud  : RQ1678
  --
  -- Historial


  -- =========================================================================================================================================================================
  --  Version     Solicitud        Fecha      Realizo        Comentario
  -- ========== =============== ============ ============== ==================================================================================================================
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SalHisEncargo
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SalHisEncargo
    --
    OPEN OUT_CURSOR FOR
  select plan_descri from sf_tplan where plan_plan = p_encargo_init;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsSalHisEncargo;
/


GRANT EXECUTE ON CN_PCONSSALHISENCARGO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSSALHISENCARGO TO RL_CN
/

