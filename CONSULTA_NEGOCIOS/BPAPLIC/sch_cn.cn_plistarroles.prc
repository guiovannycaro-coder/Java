--
-- CN_PLISTARROLES  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TROLES (Table)
--
CREATE OR REPLACE PROCEDURE CN_PListarRoles (OUT_CURSOR OUT SYS_REFCURSOR) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ListarRoles
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ListarRoles
  OPEN OUT_CURSOR FOR
  SELECT
    CN_TROLES.ROL_ID,
    CN_TROLES.ROL_NOMBRE,
    CN_TROLES.ROL_ESTADO
  FROM
    CN_TROLES
  ORDER BY
    CN_TROLES.ROL_NOMBRE;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PListarRoles;
/


GRANT EXECUTE ON CN_PLISTARROLES TO RL_CN
/

GRANT EXECUTE ON CN_PLISTARROLES TO RL_CONSULTAS_NEGOCIOS
/

