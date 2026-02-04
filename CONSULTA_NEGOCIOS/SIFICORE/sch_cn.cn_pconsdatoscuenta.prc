--
-- CN_PCONSDATOSCUENTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPLAN (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConsDatosCuenta (
  p_cuenta_init IN VARCHAR2,
    p_clase_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosCuenta
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosCuenta
    --
  OPEN OUT_CURSOR FOR
 
SELECT sf_tplan.plan_descri NOMBRE_CUENTA, sf_tplan.plan_estact codigo_estadio 
FROM sf_tplan 
where sf_tplan.plan_plan = p_cuenta_init and sf_tplan.plan_fond = p_clase_init;
 
 
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsDatosCuenta;
/


