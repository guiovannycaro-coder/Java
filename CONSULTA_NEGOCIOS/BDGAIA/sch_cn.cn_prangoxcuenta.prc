--
-- CN_PRANGOXCUENTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   MOV_INVERSIONIS (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PRangoXCuenta (
    p_cuenta_init IN VARCHAR2,
    p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

select contrato, to_char(fecmovim,'ddmmyyyy') fecha,nvl(tipmovin, '')  tip_movin,to_char(vlrmovim/100,'999,999,999,999.99') valor,
substr(conmovim,1,50) concepto,substr(subcuenta,11,2) subcta,numcufco,nrotrain,numcommo,cueafebc 
from mov_inversionis where fecmovim 
BETWEEN  to_date(p_fechaini_init,'ddmmyyyy')  and  to_date(p_fechafin_init,'ddmmyyyy')
and (cuentvir = '' ||p_cuenta_init|| '' OR
numcufco = '' ||p_cuenta_init || '' ) and nvl(tipmovin, '')  <> '38' order by fecmovim,subcta,tip_movin;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PRangoXCuenta;
/


