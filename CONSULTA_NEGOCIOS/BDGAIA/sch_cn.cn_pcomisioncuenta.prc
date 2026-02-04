--
-- CN_PCOMISIONCUENTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   COMISIONES (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PComisionCuenta (
    p_contrato_init IN VARCHAR2,
	  p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN

   OPEN OUT_CURSOR FOR

select to_char(fecmovim, 'DDMMYYYY') fecm, subcuenta, salprime,valorren,comision,LTRIM(to_char(vlrrteft,'999,999,999,999.99')) rete 
from comisiones where contrato = p_contrato_init and fecmovim >= to_date(p_fechaini_init,'DDMMYYYY') 
and fecmovim <= to_date(p_fechafin_init,'DDMMYYYY') order by fecmovim, subcuenta;


EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PComisionCuenta;
/


