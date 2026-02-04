--
-- CN_PCONMOVIMIENTODATOSCUENTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConMovimientoDatosCuenta (
  p_codigocuenta_init IN VARCHAR2,
  p_codigoclase_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el MovimientoDatosCuenta
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el MovimientoDatosCuenta
    --
  OPEN OUT_CURSOR FOR
 SELECT
    sf_tplan.plan_descri NOMBRE_CUENTA,
    sf_tplan.plan_estact codigo_estadio
  FROM
    VU_SFI.sf_tplan
  WHERE
    sf_tplan.plan_plan = p_codigocuenta_init
    AND sf_tplan.plan_fond = p_codigoclase_init;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConMovimientoDatosCuenta;
/


GRANT EXECUTE ON CN_PCONMOVIMIENTODATOSCUENTA TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONMOVIMIENTODATOSCUENTA TO RL_CN
/

GRANT EXECUTE ON CN_PCONMOVIMIENTODATOSCUENTA TO RL_INTRANET
/

