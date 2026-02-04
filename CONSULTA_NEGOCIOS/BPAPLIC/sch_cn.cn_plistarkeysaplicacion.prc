--
-- CN_PLISTARKEYSAPLICACION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TAPEX (Table)
--   CN_TAPKS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PListarKeysAplicacion (
	P_NOMBRE_APP_INIT IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ListarKeysAplicacion
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ListarKeysAplicacion
    --
	OPEN OUT_CURSOR FOR
	SELECT
		CN_TAPEX.APEX_NOMBRE,
		CN_TAPKS.APKS_ID,
		CN_TAPKS.APKS_KEY,
		CN_TAPKS.APKS_FECHA_INICIAL,
		CN_TAPKS.APKS_FECHA_EXPIRACION,
		CN_TAPKS.APKS_REVOCADO
	FROM
		CN_TAPKS
		JOIN CN_TAPEX ON CN_TAPKS.APKS_APLICACION = CN_TAPEX.APEX_ID
	WHERE
		CN_TAPEX.APEX_NOMBRE = P_NOMBRE_APP_INIT;
EXCEPTION
	WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PListarKeysAplicacion;
/


GRANT EXECUTE ON CN_PLISTARKEYSAPLICACION TO RL_CN
/

GRANT EXECUTE ON CN_PLISTARKEYSAPLICACION TO RL_CONSULTAS_NEGOCIOS
/

