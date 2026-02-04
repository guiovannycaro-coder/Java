--
-- CN_PCONSVINCPORVICULACION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   VINCULACIONES (Table)
--
CREATE OR REPLACE PROCEDURE                 CN_PConsVincPorviculacion (
    p_codvinc_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR

   Select * from scripta.vinculaciones where vinc_vinc = p_codvinc_init;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsVincPorviculacion;
/


