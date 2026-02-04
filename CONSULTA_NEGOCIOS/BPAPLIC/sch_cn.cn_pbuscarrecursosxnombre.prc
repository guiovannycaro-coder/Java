--
-- CN_PBUSCARRECURSOSXNOMBRE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TRECURSOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PBuscarRecursosXNombre (
   p_nombre_init IN VARCHAR2,
   OUT_CURSOR OUT SYS_REFCURSOR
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para BuscarRecursosXNombre
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de BuscarRecursosXNombre
    --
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
   WHERE
      CN_TRECURSOS.REC_URL = p_nombre_init;
EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PBuscarRecursosXNombre;
/


