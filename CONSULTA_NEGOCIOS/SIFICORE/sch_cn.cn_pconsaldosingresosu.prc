--
-- CN_PCONSALDOSINGRESOSU  (Procedure) 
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
CREATE OR REPLACE PROCEDURE CN_PConSaldosIngresosU (
    p_codigoclase_init IN VARCHAR2,
    p_codigocuenta_init IN VARCHAR2,
    p_fechahistorica_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SaldosIngresosU
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SaldosIngresosU
    --
    OPEN OUT_CURSOR FOR

 select 
 sum(movi_valor) ingre,
 movi_plan codigo_cuenta 
 from VU_SFI.sf_tmovi, VU_SFI.SF_TTPMV
 where movi_plan =   p_codigocuenta_init 
 and movi_fond = p_codigoclase_init
 and movi_tpmv <> 55 
 and movi_tpmv = tpmv_tpmv 
 AND movi_clase_oper <> 'C' 
 AND sf_qmovi.movi_anul_dia(movi_fond,movi_nromov) <> 'S' 
 and to_char(movi_fecmov,'DD/MM/YYYY') =  to_char(TO_DATE( p_fechahistorica_init , 'DD/MM/YYYY'),'DD/MM/YYYY') 
 and movi_valor >= 0
 group by movi_plan ;
 
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConSaldosIngresosU;
/


GRANT EXECUTE ON CN_PCONSALDOSINGRESOSU TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSALDOSINGRESOSU TO RL_CN
/

GRANT EXECUTE ON CN_PCONSALDOSINGRESOSU TO RL_INTRANET
/

