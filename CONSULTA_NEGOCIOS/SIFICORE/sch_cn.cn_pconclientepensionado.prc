--
-- CN_PCONCLIENTEPENSIONADO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPTPL (Table)
--   SF_VSAEN_PEN (View)
--   SF_TFDEI (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConClientePensionado (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ClientePensionado
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ClientePensionado
    --
    OPEN OUT_CURSOR FOR
  SELECT
        j.SAEN_PENSIONADO saen1,
        j.SAEN_CAUSAL_PENSIONADO saen2,
        j.SAEN_VIGENCIA_COND_PENSIONADO saen3
    FROM
        VU_SFI.sf_tfdei pe,
        VU_SFI.sf_tptpl t,
        VU_SFI.sf_tplan d,
        VU_SFI.SF_VSAEN_PEN j
    WHERE
        d.plan_plan = p_contratoinicial_init
        AND t.ptpl_plan(+) = d.plan_plan
        AND t.ptpl_clas = 'P'
        AND t.ptpl_tipo = 'T'
        AND t.ptpl_status = 'A'
        AND pe.fdei_fdei = t.ptpl_fdei
        AND j.saen_plan = d.plan_plan;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConClientePensionado;
/


GRANT EXECUTE ON CN_PCONCLIENTEPENSIONADO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCLIENTEPENSIONADO TO RL_CN
/

GRANT EXECUTE ON CN_PCONCLIENTEPENSIONADO TO RL_INTRANET
/

