--
-- CN_PVINCULAAUXILIARCARTERA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   DETALLE_PROYECTO_SIFI (Synonym)
--
CREATE OR REPLACE PROCEDURE         CN_PVinculaAuxiliarCartera (
    p_CodAuxiliarCartera_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR
    SELECT
        det_auxiliar_cartera auxiliarCartera
    FROM
        detalle_proyecto_sifi
    WHERE
        det_pyim IN (p_CodAuxiliarCartera_init);
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PVinculaAuxiliarCartera;
/


GRANT EXECUTE ON CN_PVINCULAAUXILIARCARTERA TO RL_GRIFUS_CONS
/

GRANT EXECUTE ON CN_PVINCULAAUXILIARCARTERA TO RL_SCRIPTA
/

