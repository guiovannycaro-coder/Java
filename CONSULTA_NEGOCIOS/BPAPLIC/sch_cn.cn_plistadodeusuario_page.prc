--
-- CN_PLISTADODEUSUARIO_PAGE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE PROCEDURE   CN_PListadoDeUsuario_page (pageNumber IN Integer, 
pageSize IN Integer, OUT_CURSOR OUT SYS_REFCURSOR) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ListadoDeUsuario_page
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ListadoDeUsuario_page
    --
  OPEN OUT_CURSOR FOR
  SELECT
    CN_TUSUARIOS.USU_ID,
    CN_TUSUARIOS.USU_NOMBRE,
    CN_TUSUARIOS.USU_USUARIO,
    UPPER(CN_TUSUARIOS.USU_ESTADO) USU_ESTADO,
    CN_TUSUARIOS.USU_ROL,
    CN_TUSUARIOS.USU_FECHA
  FROM
    CN_TUSUARIOS
    OFFSET pageNumber ROWS FETCH NEXT pageSize ROWS ONLY;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END ;
/


