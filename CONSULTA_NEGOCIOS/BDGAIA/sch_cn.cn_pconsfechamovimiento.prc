--
-- CN_PCONSFECHAMOVIMIENTO  (Procedure) 
--
--  Dependencies: 
--   DUAL (Synonym)
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PConsFechaMovimiento (
    p_fecha_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

	select to_char(to_date( p_fecha_init, 'ddmmyyyy')+1, 'ddmmyyyy') x from dual;
EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsFechaMovimiento;
/


