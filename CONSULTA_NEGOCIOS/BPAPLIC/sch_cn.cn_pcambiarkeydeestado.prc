--
-- CN_PCAMBIARKEYDEESTADO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPKS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PCambiarKeyDeEstado (
  p_idaplicacion_init IN VARCHAR2,
  p_idkEY_init IN VARCHAR2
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para CambiarKeyDeEstado
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de CambiarKeyDeEstado
    --
  UPDATE
    CN_TAPKS
  SET
    CN_TAPKS.APKS_REVOCADO = 0
  WHERE
    CN_TAPKS.APKS_ID = p_idKEY_init
    AND CN_TAPKS.APKS_APLICACION = p_idaplicacion_init;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PCambiarKeyDeEstado;
/


GRANT EXECUTE ON CN_PCAMBIARKEYDEESTADO TO RL_CN
/

GRANT EXECUTE ON CN_PCAMBIARKEYDEESTADO TO RL_CONSULTAS_NEGOCIOS
/

