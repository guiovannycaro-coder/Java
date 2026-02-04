--
-- CN_PASOCIARROLRECURSO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TRECURSOS (Table)
--   CN_TROL_REC (Table)
--
CREATE OR REPLACE PROCEDURE CN_PAsociarRolRecurso (
    p_rol_init IN VARCHAR2,
    p_recurso_init IN VARCHAR2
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para AsociarRolRecurso
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de AsociarRolRecurso
    --

  
INSERT INTO
    CN_TROL_REC (ROR_ROL,ROR_REC) VALUES (p_rol_init ,
	(SELECT REC_ID  FROM CN_TRECURSOS  WHERE  REC_URL = p_recurso_init ));

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PAsociarRolRecurso;
/


GRANT EXECUTE ON CN_PASOCIARROLRECURSO TO RL_CN
/

GRANT EXECUTE ON CN_PASOCIARROLRECURSO TO RL_CONSULTAS_NEGOCIOS
/

