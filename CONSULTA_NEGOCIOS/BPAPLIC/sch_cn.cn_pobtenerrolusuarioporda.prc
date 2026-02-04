--
-- CN_POBTENERROLUSUARIOPORDA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSU_ROL (Table)
--   CN_TROLES (Table)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PObtenerRolUsuarioPorDA (
  p_dauser_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ObtenerRolUsuarioPorDA
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ObtenerRolUsuarioPorDA
  OPEN OUT_CURSOR FOR
  SELECT
    CN_TUSUARIOS.USU_USUARIO,
    CN_TROLES.rol_id,
    CN_TROLES.rol_nombre,
    CN_TROLES.rol_estado
  FROM
    CN_TUSU_ROL
    JOIN CN_TUSUARIOS ON CN_TUSU_ROL.usr_usu = CN_TUSUARIOS.usu_id
    JOIN CN_TROLES ON CN_TUSU_ROL.usr_rol = CN_TROLES.rol_id
  WHERE
    CN_TUSUARIOS.usu_usuario = p_dauser_init order by CN_TROLES.ROL_NOMBRE;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PObtenerRolUsuarioPorDA;
/


GRANT EXECUTE ON CN_POBTENERROLUSUARIOPORDA TO RL_CN
/

GRANT EXECUTE ON CN_POBTENERROLUSUARIOPORDA TO RL_CONSULTAS_NEGOCIOS
/

