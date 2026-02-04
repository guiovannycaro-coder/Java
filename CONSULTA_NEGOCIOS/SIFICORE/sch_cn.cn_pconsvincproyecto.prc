--
-- CN_PCONSVINCPROYECTO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   DBMS_OUTPUT (Synonym)
--
CREATE OR REPLACE PROCEDURE           CN_PConsVincProyecto
(p_proyecto_init IN VARCHAR2,
OUT_CURSOR OUT SYS_REFCURSOR)
AS
BEGIN
OPEN OUT_CURSOR FOR

select * from vinculaciones where vinc_faceptado is null and vinc_vinc  = p_proyecto_init;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsVincProyecto;
/


GRANT EXECUTE ON CN_PCONSVINCPROYECTO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSVINCPROYECTO TO RL_CN
/

