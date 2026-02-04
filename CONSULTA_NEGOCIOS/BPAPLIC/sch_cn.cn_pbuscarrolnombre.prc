--
-- CN_PBUSCARROLNOMBRE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TROLES (Table)
--
CREATE OR REPLACE PROCEDURE CN_PBuscarRolNombre (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para BuscarRolNombre
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de BuscarRolNombre
    --
   OPEN OUT_CURSOR FOR
   SELECT
      CN_TROLES.ROL_ID,
      CN_TROLES.ROL_NOMBRE,
      CN_TROLES.ROL_ESTADO
   FROM
      CN_TROLES
   WHERE
      CN_TROLES.ROL_NOMBRE = p_nombre_init order by CN_TROLES.ROL_NOMBRE ASC;
EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PBuscarRolNombre;
/


GRANT EXECUTE ON CN_PBUSCARROLNOMBRE TO RL_CN
/

GRANT EXECUTE ON CN_PBUSCARROLNOMBRE TO RL_CONSULTAS_NEGOCIOS
/

