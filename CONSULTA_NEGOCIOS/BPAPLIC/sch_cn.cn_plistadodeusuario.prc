--
-- CN_PLISTADODEUSUARIO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE PROCEDURE CN_PListadoDeUsuario (OUT_CURSOR OUT SYS_REFCURSOR) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ListadoDeUsuario
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ListadoDeUsuario
    --
  OPEN OUT_CURSOR FOR
  SELECT
    CN_TUSUARIOS.USU_ID,
    CN_TUSUARIOS.USU_NOMBRE,
    CN_TUSUARIOS.USU_USUARIO,
    CN_TUSUARIOS.USU_ESTADO,
    CN_TUSUARIOS.USU_ROL,
    CN_TUSUARIOS.USU_FECHA
  FROM
    CN_TUSUARIOS
  ORDER BY
    CN_TUSUARIOS.USU_USUARIO;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PListadoDeUsuario;
/


GRANT EXECUTE ON CN_PLISTADODEUSUARIO TO RL_CN
/

GRANT EXECUTE ON CN_PLISTADODEUSUARIO TO RL_CONSULTAS_NEGOCIOS
/

