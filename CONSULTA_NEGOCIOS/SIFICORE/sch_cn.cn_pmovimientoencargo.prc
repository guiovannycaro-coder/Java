--
-- CN_PMOVIMIENTOENCARGO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QMOVI (Package)
--   SF_QMOVI (Synonym)
--   SF_TMOVI (Synonym)
--   SF_TTPMV (Synonym)
--
CREATE OR REPLACE PROCEDURE           CN_PMovimientoEncargo
(
p_cuenta_init IN VARCHAR2,
p_fechaInicial_init IN VARCHAR2,
p_fechaFinal_init IN VARCHAR2,
OUT_CURSOR OUT SYS_REFCURSOR)
AS
BEGIN
OPEN OUT_CURSOR FOR

SELECT movi_tpmv tipo, to_char(movi_fecmov,'ddmmyyyy') fec, to_char(movi_valor,'999,999,999,999.99') valor,
 movi_descri conce,movi_usua usua
 FROM SF_TMOVI, SF_TTPMV
 WHERE movi_tpmv = tpmv_tpmv AND movi_plan = p_cuenta_init AND
 movi_clase_oper <> 'C' AND sf_qmovi.movi_anul_dia(movi_fond,movi_nromov) <> 'S' AND
 MOVI_FECMOV >= TO_DATE(p_fechaInicial_init,'ddmmyyyy') AND
 MOVI_FECMOV <= TO_DATE(p_fechaFinal_init,'ddmmyyyy') ;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PMovimientoEncargo;
/


