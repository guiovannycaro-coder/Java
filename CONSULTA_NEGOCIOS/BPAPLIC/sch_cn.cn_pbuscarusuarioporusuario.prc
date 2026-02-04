--
-- CN_PBUSCARUSUARIOPORUSUARIO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PBuscarUsuarioPorUsuario (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para BuscarUsuarioPorUsuario
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de BuscarUsuarioPorUsuario
    --
    OPEN OUT_CURSOR FOR
    SELECT
        u.USU_ID,
        u.USU_NOMBRE,
        u.USU_USUARIO,
        u.USU_ESTADO,
        u.USU_ROL
    FROM
        CN_TUSUARIOS u
    WHERE
        u.USU_USUARIO = p_nombre_init;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PBuscarUsuarioPorUsuario;
/


GRANT EXECUTE ON CN_PBUSCARUSUARIOPORUSUARIO TO RL_CN
/

GRANT EXECUTE ON CN_PBUSCARUSUARIOPORUSUARIO TO RL_CONSULTAS_NEGOCIOS
/

