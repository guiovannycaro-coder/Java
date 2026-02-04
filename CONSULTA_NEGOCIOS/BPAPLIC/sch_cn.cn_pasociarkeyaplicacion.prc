--
-- CN_PASOCIARKEYAPLICACION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPKS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PAsociarKeyAplicacion(
    p_key_init IN VARCHAR2,
    p_fecha_inic_init IN VARCHAR2,
    p_fecha_fin_init IN VARCHAR2,
    p_revocado_init IN INTEGER,
    p_aplicacion_init IN INTEGER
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para AsociarKeyAplicacion
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de AsociarKeyAplicacion
    --

    INSERT INTO
        CN_TAPKS (
            APKS_KEY,
            APKS_FECHA_INICIAL,
            APKS_FECHA_EXPIRACION,
            APKS_REVOCADO,
            APKS_APLICACION
        )
    VALUES
        (
            p_key_init,
            to_date(p_fecha_inic_init, 'DD/MM/YYYY'),
            to_date(p_fecha_fin_init, 'DD/MM/YYYY'),
            p_revocado_init,
            p_aplicacion_init
        );
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
RAISE;
END CN_PAsociarKeyAplicacion;
/


GRANT EXECUTE ON CN_PASOCIARKEYAPLICACION TO RL_CN
/

GRANT EXECUTE ON CN_PASOCIARKEYAPLICACION TO RL_CONSULTAS_NEGOCIOS
/

