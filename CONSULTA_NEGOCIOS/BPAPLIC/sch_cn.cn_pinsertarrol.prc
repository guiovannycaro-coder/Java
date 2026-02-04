--
-- CN_PINSERTARROL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TROLES (Table)
--
CREATE OR REPLACE PROCEDURE CN_PInsertarRol (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para InsertarRol
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de InsertarRol
    --
    INSERT INTO
        CN_TROLES (ROL_NOMBRE, ROL_ESTADO)
    VALUES
        (p_nombre_init, p_estado_init);
COMMIT;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PInsertarRol;
/


GRANT EXECUTE ON CN_PINSERTARROL TO RL_CN
/

GRANT EXECUTE ON CN_PINSERTARROL TO RL_CONSULTAS_NEGOCIOS
/

