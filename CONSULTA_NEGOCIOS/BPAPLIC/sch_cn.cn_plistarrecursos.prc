--
-- CN_PLISTARRECURSOS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TRECURSOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PListarRecursos (OUT_CURSOR OUT SYS_REFCURSOR) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ListarRecursos
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ListarRecursos
  OPEN OUT_CURSOR FOR
  SELECT
    CN_TRECURSOS.REC_ID,
    CN_TRECURSOS.REC_NOMBRE,
    CN_TRECURSOS.REC_PADRE,
    CN_TRECURSOS.REC_URL,
    CN_TRECURSOS.REC_MENU,
    CN_TRECURSOS.REC_APLICACION,
    CN_TRECURSOS.REC_DESCRIP,
    CN_TRECURSOS.REC_ESTADO
  FROM
    CN_TRECURSOS
  ORDER BY
    CN_TRECURSOS.REC_NOMBRE;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PListarRecursos;
/


GRANT EXECUTE ON CN_PLISTARRECURSOS TO RL_CN
/

GRANT EXECUTE ON CN_PLISTARRECURSOS TO RL_CONSULTAS_NEGOCIOS
/

