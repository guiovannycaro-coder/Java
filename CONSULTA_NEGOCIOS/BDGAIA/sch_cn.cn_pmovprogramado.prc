--
-- CN_PMOVPROGRAMADO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   MOVIN_GENERADOS (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PMovProgramado (
    p_contrato_init IN VARCHAR2,
    p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

select conmovim, logonidx, codentfc, to_char(fecmovim, 'DDMMYYYY') fecha,tipmovin,idenbene,
to_char(vlrmovca/100, '999,999,999,999.00') valor,	tiptrain,substr(nombenef,1,60) benef,
	flaact06, to_char(((vlrmovre/100)*(vlrmovun/100000))/100, '999,999,999,999.99')ret,	
	to_char(vlrproan/100,'999,999,999,999.99')retiva, 	to_char(vlrprode/100, '999,999,999,999.99')retica  
	from movin_generados
	where  contrato = p_contrato_init and fecmovim >= to_date(p_fechaini_init,'DDMMYYYY') and 
	fecmovim <= to_date(p_fechafin_init,'DDMMYYYY')  order by fecmovim;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PMovProgramado;
/


