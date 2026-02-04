--
-- CN_PCONCLIENTE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TGERE (Table)
--   SF_QPLAN (Package)
--   SF_TDRCL (Table)
--   SF_TPTPL (Table)
--   SF_TTPPA (Table)
--   SF_QPLAN (Synonym)
--   SF_TFDEI (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConCliente (
  p_cedula_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ConCliente
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ConCliente
    --
  OPEN OUT_CURSOR FOR

   SELECT
    sf_tplan.plan_fond fondo,
    SF_TPLAN.PLAN_PLAN CONTRATO,
    SF_TPLAN.PLAN_DIGITO digito,
    Decode(sf_tptpl.ptpl_clas, 'P', 'Principal', 'Secundario') clase,
    SF_TFDEI.FDEI_NOMBRE NOMBRE_INVERSIONISTA,
    to_char(SF_TPLAN.PLAN_FECING, 'dd/mm/yyyy') FECHAa,
    SF_TPLAN.plan_descri nombre_cuenta,
    SF_TPLAN.plan_estact ESTADO,
    to_char(sf_tplan.plan_feccan, 'dd/mm/yyyy') fechac,
    g.gere_descri ejecutivo,
    d.drcl_tele tele,
    substr(
      sf_qplan.trae_dir_ciud(sf_tptpl.ptpl_fond, sf_tptpl.ptpl_plan, 'D'),
      1,
      35
    ) dire,
    sf_qplan.trae_dir_ciud(sf_tptpl.ptpl_fond, sf_tptpl.ptpl_plan, 'C') ciu,
    TPPA_DESCRI Compartimiento,sf_tptpl.ptpl_status clasetitu,SF_TFDEI.FDEI_STAT estadot
  FROM
    VU_SFI.SF_TPLAN,
    VU_SFI.SF_TPTPL,
    VU_SFI.SF_TFDEI,
    VU_SFI.sf_tgere g,
    VU_SFI.sf_tdrcl d,
    VU_SFI.SF_TTPPA p
  WHERE
    SF_TPTPL.PTPL_PLAN(+) = SF_TPLAN.PLAN_PLAN
    AND SF_TFDEI.FDEI_FDEI = p_cedula_init
    AND SF_TPTPL.PTPL_FDEI = SF_TFDEI.FDEI_FDEI
    AND sf_tplan.plan_gere_pd = g.gere_gere(+)
    AND sf_tptpl.ptpl_fdei = d.drcl_fdei(+)
    AND sf_tptpl.ptpl_tpdr = d.drcl_tpdr(+)
    AND TPPA_TPPA (+) = PLAN_TPPA;
	
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConCliente;
/


GRANT EXECUTE ON CN_PCONCLIENTE TO RL_CN
/

GRANT EXECUTE ON CN_PCONCLIENTE TO RL_INTRANET
/

