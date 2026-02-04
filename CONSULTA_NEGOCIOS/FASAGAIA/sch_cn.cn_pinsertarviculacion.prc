--
-- CN_PINSERTARVICULACION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   VINCULACIONES (Table)
--
CREATE OR REPLACE PROCEDURE         CN_PInsertarViculacion(
    p_codigo_init IN NUMBER,
    p_proyecto_init IN NUMBER,
    p_encargo_init IN VARCHAR2,
    p_identif_init IN NUMBER,
    p_sysdate_init IN VARCHAR2,
    p_remoteuser_init IN VARCHAR2
) AS
BEGIN
    insert into scripta.vinculaciones (vinc_vinc, vinc_pyim, vinc_plan, vinc_nit, vinc_fcrea, vinc_usucrea)
    values (p_codigo_init, p_proyecto_init, p_encargo_init, p_identif_init,
            TO_DATE(p_sysdate_init, 'MM/DD/YYYY'), p_remoteuser_init);
    COMMIT;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
    RAISE;
END CN_PInsertarViculacion;
/


