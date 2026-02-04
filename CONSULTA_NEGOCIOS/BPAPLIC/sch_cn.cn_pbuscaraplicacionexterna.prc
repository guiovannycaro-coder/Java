--
-- CN_PBUSCARAPLICACIONEXTERNA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPEX (Table)
--
CREATE OR REPLACE PROCEDURE CN_PBuscarAplicacionExterna(
   p_nombre_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para BuscarAplicacionExterna
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de BuscarAplicacionExterna
    --

  
   OPEN OUT_CURSOR FOR
   SELECT
      APEX_ID,
      APEX_NOMBRE
   FROM
      CN_TAPEX
   WHERE
      APEX_NOMBRE = p_nombre_init;
EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PBuscarAplicacionExterna;
/


GRANT EXECUTE ON CN_PBUSCARAPLICACIONEXTERNA TO RL_CN
/

GRANT EXECUTE ON CN_PBUSCARAPLICACIONEXTERNA TO RL_CONSULTAS_NEGOCIOS
/

