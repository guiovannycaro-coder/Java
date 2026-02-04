--
-- CN_PDIASANT  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SALDOS_HISTORICOS (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PDiaSant (
    p_contrato_init IN VARCHAR2,
	p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR
	select to_char(feultval, 'DDMMYYYY') fecha, to_char(saldo_diario/100,'999,999,999,999.99') saldo 
	from saldos_historicos 
	where contrato = p_contrato_init and feultval >= to_date(p_fechaini_init,'DDMMYYYY') 
	and feultval <= to_date(p_fechafin_init,'DDMMYYYY') order by feultval;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PDiaSant;
/


