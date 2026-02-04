--
-- CN_PINSERTARUSUARIO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PInsertarUsuario (p_dauser_init IN VARCHAR2) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para InsertarUsuario
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de InsertarUsuario
    --
    INSERT INTO
        CN_TUSUARIOS (USU_USUARIO, USU_ESTADO)
    VALUES
        (p_dauser_init, 'ACTIVO');
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PInsertarUsuario;
/


GRANT EXECUTE ON CN_PINSERTARUSUARIO TO RL_CN
/

GRANT EXECUTE ON CN_PINSERTARUSUARIO TO RL_CONSULTAS_NEGOCIOS
/

