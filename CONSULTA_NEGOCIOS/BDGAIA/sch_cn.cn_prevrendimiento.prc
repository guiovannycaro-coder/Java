--
-- CN_PREVRENDIMIENTO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   INVERSIONISTAS (Synonym)
--
CREATE OR REPLACE PROCEDURE               CN_PrevRendimiento (
    p_porcentaje_init IN VARCHAR2,
    p_contratoini_init IN VARCHAR2,
	 p_contratofin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

 select i.contrato,substr(i.nomxxinv,1,45) inversionista,ltrim(to_char(round(i.salmespr,2),'999,999,999,999,999.99')) saldo,
 ltrim(to_char(round((i.salmespr * p_porcentaje_init),2),'999,999,999,999,999.99')) saldo99,
 ltrim(to_char(round(i.movingre,2),'999,999,999,999,999.99')) ingre,ltrim(to_char(round(i.movimdia),'999,999,999,999,999.99')) egres,
 i.flacance cancel,i.ciufcoxx from inversionistas i where i.contrato like nvl(upper ( '%' || p_contratoini_init || '%'  ),i.contrato)
 and i.contrato like nvl(upper ( '%' || p_contratofin_init || '%'  ),i.contrato) order by contrato;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PrevRendimiento;
/


