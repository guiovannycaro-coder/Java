--
-- CN_PSALDOSPORCENTAJE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   INVERSIONISTAS (Synonym)
--   SUBCUENTA (Synonym)
--
CREATE OR REPLACE PROCEDURE               CN_PSaldosPorcentaje (
    p_contrato_init IN VARCHAR2,
    p_porcentaje_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

	select to_char(((s.vlrrtfcapit - rtfcapitex)-s.movrtfcapit+s.rtfcapitdia)/100,'999,999,999,999.99') contin,
	to_char(((s.vlrrtfrendi - s.rtfrendiex)-s.movrtfrendi+s.rtfrendidia)/100,'999,999,999,999.99') rendim,
	i.contrato,substr(i.nomxxinv,1,60) inversionista,LTRIM (to_char(i.salmespr/100 ,'999,999,999,999,999.99')) saldo,
	LTRIM (to_char(((i.salmespr/100) * to_number(p_porcentaje_init,9.99)),'999,999,999,999,999.99')) saldo99,
	LTRIM (to_char(round(i.movingre,2),'999,999,999,999,999.99')) ingre,LTRIM (to_char(round(i.movimdia,2),'999,999,999,999,999.99')) egres,
	i.flacance,i.ciufcoxx, i.multifondo from inversionistas i, subcuenta s where 
	i.contrato like nvl(upper ('%' || p_contrato_init || '%' ),i.contrato )  and 
	s.contrato like nvl(upper ('%' || p_contrato_init || '%' ),s.contrato ) 
	order by s.subcuenta;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PSaldosPorcentaje;
/


