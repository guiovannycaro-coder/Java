--
-- CN_PCONSSUBCUENTAHISTORICO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TSCPL (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConsSubcuentaHistorico (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SubcuentaHistorico
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SubcuentaHistorico
    --
    OPEN OUT_CURSOR FOR
  select scpl_suct subcuenta from sf_tscpl where scpl_plan = p_encargo_init order by scpl_suct;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsSubcuentaHistorico;
/


GRANT EXECUTE ON CN_PCONSSUBCUENTAHISTORICO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSSUBCUENTAHISTORICO TO RL_CN
/

