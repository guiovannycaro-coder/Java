--
-- CN_PDESAASOCIARROL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSU_ROL (Table)
--
CREATE OR REPLACE PROCEDURE CN_PDesaAsociarRoL (
    p_dauser_init IN VARCHAR2,
    p_rol_init IN VARCHAR2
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para DesaAsociarRoL
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de DesaAsociarRoL
    --
    DELETE FROM
        CN_TUSU_ROL
    WHERE
        CN_TUSU_ROL.USR_USU = p_dauser_init
        AND CN_TUSU_ROL.USR_ROL = p_rol_init;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PDesaAsociarRoL;
/


GRANT EXECUTE ON CN_PDESAASOCIARROL TO RL_CN
/

GRANT EXECUTE ON CN_PDESAASOCIARROL TO RL_CONSULTAS_NEGOCIOS
/

