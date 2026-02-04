--
-- CN_PMOVIMIENTOINVES  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   MOV_INVERSIONIS (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PMovimientoInves (
    p_contrato_init IN VARCHAR2,
    p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

   select nrotrain, (rtfrendi/100) rencob,(rtfrendirepo) v_rendirepo,to_char(fecmovim,'DDMMYYYY') fecha,tipmovin,
   to_char(vlrmovim/100,'999,999,999,999.99') valor,substr(conmovim,1,50) concepto,substr(subcuenta,11,2) subcta,numcufco,
   to_char(vlrcontingencia/100,'999,999,999.99') conrep, (rtfcapit/100) concob,(rtfcapitrepo) v_rtfcapitrepo, 
   to_char(vlrcontingrendi/100,'999,999,999.99') renrep from mov_inversionis 
   where contrato = p_contrato_init and fecmovim >= to_date(p_fechaini_init,'ddmmyyyy')
   and fecmovim <=  to_date(p_fechafin_init,'ddmmyyyy')  and tipmovin <> '38' and tipmovin <> '91' 
   and tipmovin <> '92' and tipmovin <> '46' order by fecmovim,subcta,tipmovin;
EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PMovimientoInves;
/


