--
-- CN_PCONINVERSION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TACME (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConInversion (
    p_codigofondo_init IN VARCHAR2,
    p_codigocuenta_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ConInversion
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ConInversion
    --
    OPEN OUT_CURSOR FOR
      SELECT
        SUM(acme_saldo) inversiones
    FROM
         VU_SFI.sf_tacme
    WHERE
        acme_fond = p_codigofondo_init
        AND acme_plan = p_codigocuenta_init
        AND acme_opin <> 1
    GROUP BY
        acme_plan;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConInversion;
/


GRANT EXECUTE ON CN_PCONINVERSION TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONINVERSION TO RL_CN
/

GRANT EXECUTE ON CN_PCONINVERSION TO RL_INTRANET
/

