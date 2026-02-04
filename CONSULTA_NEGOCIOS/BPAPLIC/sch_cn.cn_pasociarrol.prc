--
-- CN_PASOCIARROL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSU_ROL (Table)
--
CREATE OR REPLACE PROCEDURE CN_PAsociarRol (
    p_dauser_init IN VARCHAR2,
    p_rol_init IN VARCHAR2
) AS BEGIN
--
  --
  --
  -- Creado por : gml
  -- Fecha      : 23/08/2021
  -- Solicitud  : RQ1678
  --
  -- Historial


  -- =========================================================================================================================================================================
  --  Version     Solicitud        Fecha      Realizo        Comentario
  -- ========== =============== ============ ============== ==================================================================================================================
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para AsociarRol
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de AsociarRol
    --

    INSERT INTO
        CN_TUSU_ROL (USR_USU, USR_ROL)
    VALUES
        (p_dauser_init, p_rol_init);
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PAsociarRol;
/


GRANT EXECUTE ON CN_PASOCIARROL TO RL_CN
/

GRANT EXECUTE ON CN_PASOCIARROL TO RL_CONSULTAS_NEGOCIOS
/

