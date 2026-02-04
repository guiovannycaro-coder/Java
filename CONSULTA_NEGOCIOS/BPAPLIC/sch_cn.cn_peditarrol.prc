--
-- CN_PEDITARROL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TROLES (Table)
--
CREATE OR REPLACE PROCEDURE CN_PEditarRol (
    p_codigo_init IN VARCHAR2,
    p_nombre_init IN VARCHAR2,
    p_estado_init IN VARCHAR2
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para EditarRol
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de EditarRol
    --
    UPDATE
        CN_TROLES
    SET
        ROL_NOMBRE = p_nombre_init,
        ROL_ESTADO = p_estado_init
    WHERE
        ROL_ID = p_codigo_init;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PEditarRol;
/


GRANT EXECUTE ON CN_PEDITARROL TO RL_CN
/

GRANT EXECUTE ON CN_PEDITARROL TO RL_CONSULTAS_NEGOCIOS
/

