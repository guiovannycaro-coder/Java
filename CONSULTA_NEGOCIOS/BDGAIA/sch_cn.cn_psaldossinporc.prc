--
-- CN_PSALDOSSINPORC  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   INVERSIONISTAS (Synonym)
--
CREATE OR REPLACE PROCEDURE               CN_PSaldosSinPorc (
    p_contrato_init IN VARCHAR2,
    p_porcentaje_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

select i.contrato,substr(i.nomxxinv,1,60) inversionista,LTRIM (to_char(i.salmespr/100,'999,999,999,999,999.99')) saldo,
LTRIM (to_char(((i.salmespr/100) * p_porcentaje_init),'999,999,999,999,999.99')) saldo99,
LTRIM (to_char(round(i.movingre,2),'999,999,999,999,999.99')) ingre,
LTRIM (to_char(round(i.movimdia,2),'999,999,999,999,999.99')) egres,i.flacance,i.ciufcoxx, i.multifondo
 from inversionistas i 
 where i.contrato = p_contrato_init;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PSaldosSinPorc;
/


