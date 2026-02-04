--
-- CN_PINSERTARNUEVAAPLICACION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPEX (Table)
--
CREATE OR REPLACE PROCEDURE CN_PInsertarNuevaAplicacion (p_nombre_init IN VARCHAR2) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para InsertarNuevaAplicacion
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de InsertarNuevaAplicacion
    --
    INSERT INTO
        CN_TAPEX (APEX_NOMBRE)
    VALUES
        (p_nombre_init);
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PInsertarNuevaAplicacion;
/


GRANT EXECUTE ON CN_PINSERTARNUEVAAPLICACION TO RL_CN
/

GRANT EXECUTE ON CN_PINSERTARNUEVAAPLICACION TO RL_CONSULTAS_NEGOCIOS
/

