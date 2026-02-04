--
-- CN_PCONSVINCANULAR  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   VINCULACIONES (Synonym)
--
CREATE OR REPLACE PROCEDURE          CN_PConsVincAnular
(p_vinculacion_init IN VARCHAR2)
AS
BEGIN

update  vinculaciones set vinc_solicitud =  'Anulada'   where   vinc_vinc  = p_vinculacion_init;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsVincAnular;
/


