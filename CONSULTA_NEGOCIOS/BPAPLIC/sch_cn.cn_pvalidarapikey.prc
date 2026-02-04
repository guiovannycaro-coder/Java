--
-- CN_PVALIDARAPIKEY  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPEX (Table)
--   CN_TAPKS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PValidarApiKey (
    p_nombre_api_init IN VARCHAR2,
    p_token_init IN VARCHAR2,
    p_valido_out OUT NUMBER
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ValidarApiKey
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ValidarApiKey
    DECLARE
        /* 0: invalido, 1: valido */
        p_valido NUMBER := 0;
BEGIN
    /* si el token es igual al recibido y no esta revocado y no ha expirado del api key dado */
    SELECT
        1 INTO p_valido
    FROM
        CN_TAPKS t1
        JOIN CN_TAPEX t2 ON t1.APKS_APLICACION = t2.APEX_ID
    WHERE
        t2.APEX_NOMBRE = p_nombre_api_init
        AND t1.APKS_REVOCADO = 1
        AND SYSDATE <= t1.APKS_FECHA_EXPIRACION
        AND t1.APKS_KEY = p_token_init;
/* salida final */
p_valido_out := p_valido;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
    /* salida final */
    p_valido_out := p_valido;
WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END;
END CN_PValidarApiKey;
/


GRANT EXECUTE ON CN_PVALIDARAPIKEY TO RL_CN
/

GRANT EXECUTE ON CN_PVALIDARAPIKEY TO RL_CONSULTAS_NEGOCIOS
/

