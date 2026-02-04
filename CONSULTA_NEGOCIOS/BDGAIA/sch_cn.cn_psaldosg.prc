--
-- CN_PSALDOSG  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   ESTADO_FONDO (Synonym)
--
CREATE OR REPLACE PROCEDURE               CN_PSaldosG (
    p_contrato_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

	select (disponible/100) por from estado_fondo where negociox = substr(p_contrato_init , 1,4);

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PSaldosG;
/


