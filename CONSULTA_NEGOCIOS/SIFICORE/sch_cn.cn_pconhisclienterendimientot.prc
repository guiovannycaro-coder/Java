--
-- CN_PCONHISCLIENTERENDIMIENTOT  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TTPPA (Table)
--   SF_TTPMV (Table)
--   SF_TINCI (Table)
--   SF_TPLAN (Table)
--   SF_TMOVI (Table)
--   SF_TACDI (Table)
--   SF_TCOPL (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConHisClienteRendimientoT (
    p_contratoinicial_init IN VARCHAR2,
    p_contratofinal_init IN VARCHAR2,
    p_fechainicial_init IN VARCHAR2,
    p_fechafinal_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el HisClienteRendimientoT
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el HisClienteRendimientoT
    --
    
    OPEN OUT_CURSOR FOR
    SELECT
        to_char(acdi_feccie, 'dd/mm/yyyy') fecm,
        acdi_plan codigo_cuenta,
        acdi_opin opcion,
        LTRIM(to_char(Acdi_SALDO, '999,999,999,999,999.99')) saldo,
        (ACDI_RENDIM - ACDI_COMISO) rendim,
        copl_vCOMISion comis,
        CASE
            WHEN acdi_Retenc = 0 THEN(
                SELECT
                    nvl(SUM(mv.movi_valor), 0)
                FROM
                    VU_SFI.sf_tmovi mv,
                    VU_SFI.sf_ttpmv tp
                WHERE
                    tp.tpmv_clin = 'RR'
                    AND mv.movi_tpmv = tp.tpmv_tpmv
                    AND mv.movi_plan = sf_tacdi.acdi_plan
                    AND mv.movi_fecmov = sf_tacdi.acdi_feccie
            )
            ELSE ACDI_RETENC
        END Rete,
CASE
            WHEN inci_uninet <> 0 THEN LTRIM(to_char(Acdi_SALDO / inci_uninet, '999,999,999,999.999999'))
            ELSE '0'
        END saluni,
        TPPA_DESCRI,
       LTRIM( to_char(
            (
                SELECT
                    nvl(SUM(mv.movi_valor), 0)
                FROM
                    VU_SFI.sf_tmovi mv,
                    VU_SFI.sf_ttpmv tp
                WHERE
                    tp.tpmv_clin = 'RD'
                    AND mv.movi_tpmv = tp.tpmv_tpmv
                    AND mv.movi_plan = sf_tacdi.acdi_plan
                    AND mv.movi_fecmov = sf_tacdi.acdi_feccie
            ),
            '999,999,999,999.99'
        )) vlr_ajus_rend
    FROM
        VU_SFI.sf_tacdi,
        VU_SFI.sf_tinci,
        VU_SFI.sf_tcopl,
        VU_SFI.SF_TTPPA,
        VU_SFI.sf_tplan
    WHERE
        acdi_plan >= p_contratoinicial_init
        AND acdi_plan <= p_contratofinal_init
        AND acdi_feccie >= to_date(p_fechainicial_init, 'DDMMYYYY')
        AND acdi_feccie < to_date(p_fechafinal_init, 'DDMMYYYY') + 1
        AND inci_fond = acdi_fond + 0
        AND inci_feccie = acdi_feccie + 0
        AND inci_opin = acdi_opin || ''
        AND copl_fond(+) = acdi_fond + 0
        AND copl_plan(+) = acdi_plan + 0
        AND copl_feccie(+) = acdi_feccie + 0
        AND copl_OpIn(+) = acdi_OpIn || ''
        AND TPPA_TPPA(+) = PLAN_TPPA || ''
        AND plan_plan = acdi_plan(+)
    ORDER BY
        acdi_feccie,
        acdi_plan;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConHisClienteRendimientoT;
/


GRANT EXECUTE ON CN_PCONHISCLIENTERENDIMIENTOT TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONHISCLIENTERENDIMIENTOT TO RL_CN
/

GRANT EXECUTE ON CN_PCONHISCLIENTERENDIMIENTOT TO RL_INTRANET
/

