--
-- CN_PLOG  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TLCON_CONSULTAS (Table)
--
CREATE OR REPLACE PROCEDURE                        CN_PLog(
    p_usuario_init IN VARCHAR2,
    p_uri_init IN VARCHAR2,
    p_ip_init IN VARCHAR2
) AS BEGIN
    INSERT INTO
        CN_TLCON_CONSULTAS (LCON_USUARIO, LCON_EQUIPO, LCON_OPCION)
    VALUES
        (p_usuario_init, p_uri_init, p_ip_init);
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PLog;
/


GRANT EXECUTE ON CN_PLOG TO RL_CN
/

GRANT EXECUTE ON CN_PLOG TO RL_CONSULTAS_NEGOCIOS
/

