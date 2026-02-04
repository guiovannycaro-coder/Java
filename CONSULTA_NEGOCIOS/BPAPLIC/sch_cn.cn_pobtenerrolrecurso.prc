--
-- CN_POBTENERROLRECURSO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TRECURSOS (Table)
--   CN_TROL_REC (Table)
--   CN_TROLES (Table)
--
CREATE OR REPLACE PROCEDURE CN_PObtenerRolRecurso (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ObtenerRolRecurso
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ObtenerRolRecurso
  OPEN OUT_CURSOR FOR
  SELECT
    CN_TRECURSOS.REC_ID,
    CN_TRECURSOS.REC_NOMBRE,
    CN_TRECURSOS.REC_PADRE,
    CN_TRECURSOS.REC_URL,
    CN_TRECURSOS.REC_MENU,
    CN_TRECURSOS.REC_APLICACION,
    CN_TRECURSOS.REC_DESCRIP,
    CN_TRECURSOS.REC_ESTADO
  FROM
    CN_TROLES
    JOIN CN_TROL_REC ON CN_TROLES.ROL_ID = CN_TROL_REC.ROR_ROL
    JOIN CN_TRECURSOS ON CN_TROL_REC.ROR_REC = CN_TRECURSOS.REC_ID
  WHERE
    CN_TROLES.ROL_NOMBRE = p_nombre_init
  ORDER BY
    CN_TRECURSOS.REC_MENU desc;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PObtenerRolRecurso;
/


GRANT EXECUTE ON CN_POBTENERROLRECURSO TO RL_CN
/

GRANT EXECUTE ON CN_POBTENERROLRECURSO TO RL_CONSULTAS_NEGOCIOS
/

