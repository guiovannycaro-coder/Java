--
-- CN_PLISTARAPLICACIONEXTERNA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPEX (Table)
--
CREATE OR REPLACE PROCEDURE CN_PListarAplicacionExterna (OUT_CURSOR OUT SYS_REFCURSOR) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ListarAplicacionExterna
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ListarAplicacionExterna
    --
  OPEN OUT_CURSOR FOR
  SELECT
    APEX_ID,
    APEX_NOMBRE
  FROM
    CN_TAPEX;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PListarAplicacionExterna;
/


GRANT EXECUTE ON CN_PLISTARAPLICACIONEXTERNA TO RL_CN
/

GRANT EXECUTE ON CN_PLISTARAPLICACIONEXTERNA TO RL_CONSULTAS_NEGOCIOS
/

