--
-- CN_PCONSALDOSCLIENTECONTRATO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPTPL (Table)
--   SF_TFDEI (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConSaldosClienteContrato (
    p_contratoinicial_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SaldosClienteContrato 
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SaldosClienteContrato 
    --
    OPEN OUT_CURSOR FOR
       SELECT
        pe.fdei_fdei codigo_persona,
        pe.fdei_nombre1 nombre1,
        pe.fdei_nombre2 nombre2,
        pe.fdei_apell1 apellido1,
        pe.fdei_apell2 apellido2
    FROM
        VU_SFI.sf_tfdei pe,
        VU_SFI.sf_tptpl t,
        VU_SFI.sf_tplan d
    WHERE
        d.plan_plan = p_contratoinicial_init
        AND t.ptpl_plan(+) = d.plan_plan
        AND t.ptpl_clas = 'P'
        AND t.ptpl_tipo = 'T'
        AND t.ptpl_status = 'A'
        AND pe.fdei_fdei = t.ptpl_fdei;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConSaldosClienteContrato;
/


GRANT EXECUTE ON CN_PCONSALDOSCLIENTECONTRATO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSALDOSCLIENTECONTRATO TO RL_CN
/

GRANT EXECUTE ON CN_PCONSALDOSCLIENTECONTRATO TO RL_INTRANET
/

