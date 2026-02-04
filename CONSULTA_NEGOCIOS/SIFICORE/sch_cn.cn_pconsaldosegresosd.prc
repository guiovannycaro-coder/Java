--
-- CN_PCONSALDOSEGRESOSD  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QMOVI (Package)
--   SF_QMOVI (Synonym)
--   SF_TTPMV (Table)
--   SF_TMOVI (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConSaldosEgresosD (
  p_codigoclase_init IN VARCHAR2,
  p_codigocuenta_init IN VARCHAR2,
  p_dateformated_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SaldosEgresosD
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SaldosEgresosD
    --
  OPEN OUT_CURSOR FOR
  SELECT
    SUM(movi_valor) ingre,
    movi_plan codigo_cuenta
  FROM
    	 VU_SFI.sf_tmovi,
    	 VU_SFI.SF_TTPMV
  WHERE
    movi_plan = p_codigoclase_init
    AND movi_fond = p_codigocuenta_init
    AND movi_tpmv <> 55
    AND movi_tpmv = tpmv_tpmv
    AND movi_clase_oper <> 'C'
    AND sf_qmovi.movi_anul_dia(movi_fond, movi_nromov) <> 'S'
    AND to_char(movi_fecmov, 'MM/DD/YYYY') = to_char(
      TO_DATE(p_dateformated_init, 'MM/DD/YYYY'),
      'MM/DD/YYYY'
    )
    AND movi_valor >= 0
  GROUP BY
    movi_plan;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConSaldosEgresosD;
/


GRANT EXECUTE ON CN_PCONSALDOSEGRESOSD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSALDOSEGRESOSD TO RL_CN
/

GRANT EXECUTE ON CN_PCONSALDOSEGRESOSD TO RL_INTRANET
/

