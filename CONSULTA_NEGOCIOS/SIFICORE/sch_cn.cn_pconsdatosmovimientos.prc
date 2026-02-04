--
-- CN_PCONSDATOSMOVIMIENTOS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   FD_TPYIM (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PConsDatosMovimientos (
    p_agrupado_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosMovimientos 
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosMovimientos 
    --
   OPEN OUT_CURSOR FOR

SELECT p.PYIM_PLAN codigo_proyecto,p.PYIM_DESCRI nombre_proyecto,p.PYIM_PYIM codigo_preventa 
from fd_tpyim p 
where 
p.PYIM_PYIM=p_agrupado_init;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsDatosMovimientos;
/


