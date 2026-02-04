--
-- CN_PDESAASOCIARROLRECURSO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TRECURSOS (Table)
--   CN_TROL_REC (Table)
--   CN_TROLES (Table)
--
CREATE OR REPLACE PROCEDURE CN_PDesaAsociarRoLRecurso (
    p_rol_init IN VARCHAR2,
    p_recurso_init IN VARCHAR2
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para DesaAsociarRoLRecurso
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de DesaAsociarRoLRecurso
    --
    DECLARE
        p_rol_ID NUMBER;
p_recurso_ID NUMBER;
BEGIN
    /* consulta el id del rol a partir del nombre */
    SELECT
        ROL_ID INTO p_rol_ID
    FROM
        CN_TROLES
    WHERE
        ROL_NOMBRE = p_rol_init;
/* consulta el id del recurso a partir de la url */
SELECT
    REC_ID INTO p_recurso_ID
FROM
    CN_TRECURSOS
WHERE
    REC_URL = p_recurso_init;
/* elimina la relacion del recurso y el rol */
DELETE FROM
    CN_TROL_REC
WHERE
    CN_TROL_REC.ror_rol = p_rol_ID
    AND CN_TROL_REC.ror_rec = p_recurso_ID;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END;
END CN_PDesaAsociarRoLRecurso;
/


GRANT EXECUTE ON CN_PDESAASOCIARROLRECURSO TO RL_CN
/

GRANT EXECUTE ON CN_PDESAASOCIARROLRECURSO TO RL_CONSULTAS_NEGOCIOS
/

