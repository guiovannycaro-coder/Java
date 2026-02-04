--
-- CN_PACTIVARDESACTIVARUSUARIO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PActivarDesactivarUsuario (
    p_dauser_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ActivarDesactivarUsuario
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ActivarDesactivarUsuario
    --

    UPDATE
        CN_TUSUARIOS
    SET
        CN_TUSUARIOS.USU_ESTADO = p_estado_init
    WHERE
        CN_TUSUARIOS.USU_USUARIO = p_dauser_init;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PActivarDesactivarUsuario;
/


GRANT EXECUTE ON CN_PACTIVARDESACTIVARUSUARIO TO RL_CN
/

GRANT EXECUTE ON CN_PACTIVARDESACTIVARUSUARIO TO RL_CONSULTAS_NEGOCIOS
/

