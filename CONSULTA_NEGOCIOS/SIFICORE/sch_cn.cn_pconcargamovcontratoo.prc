--
-- CN_PCONCARGAMOVCONTRATOO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TMOVI_HIST (Table)
--   SF_QMOVI (Package)
--   ALIANZA_TRAE_OBSERVA (Function)
--   SF_TTPPA (Table)
--   GE_QAUXIL (Package)
--   SF_QMOVI (Synonym)
--   GE_QAUXIL (Synonym)
--   SF_TTPMV (Table)
--   SF_TDTIN (Table)
--   SF_TDTEG (Table)
--   GE_TAUXIL (Table)
--   SF_TPLAN (Table)
--   SF_TMOVI (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConCargaMovContratoO (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ConCargaMovContratoO
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ConCargaMovContratoO
    --
DECLARE
--convierte las fechas de texto a date
fecha_inicial_date date := to_date(p_fechainicial_init, 'DDMMYYYY');
fecha_final_date date := to_date(p_fechafinal_init, 'DDMMYYYY');

BEGIN
    OPEN OUT_CURSOR FOR
    SELECT
        A.MOVI_FOND codigo_clase,
        plan_descri nombre_cuenta,
        A.movi_suct subcta,
        A.MOVI_DESCRI concepto,
        t.TPMV_DESCRI transaccion,
        MOVI_VALOR valor,
        A.MOVI_PLAN codigo_cuenta,
        TO_CHAR(A.MOVI_FECMOV, 'dd/mm/yyyy') fecha,
        A.MOVI_NROMOV comprobante,
        de.DTEG_FPAG formapago,
        A.MOVI_NROMOV movto,
        ge_qauxil.Nro_Id(A.movi_auxi_fe) Nro_id_FE,
        ge_qauxil.Nombre(ge_qauxil.Nro_Id(A.movi_auxi_fe)) Nombre_FE,
        A.MOVI_TPMV,
        t.TPMV_TPMV tipo,
        A.MOVI_OFIC oficina,
        A.MOVI_USUA usuario,
        CASE
            WHEN A.MOVI_VALOR < 0 THEN NVL(ce.auxi_nit, 0)
            ELSE NVL(i.auxi_nit, 0)
        END cuenta_bancaria,
        r.auxi_nit idbenef,
        de.DTEG_BENEFI_DESCRI benef,
        vu_sfi.alianza_trae_observa(movi_ctop, movi_fecmov, movi_valor) observ,
        TPPA_DESCRI
    FROM
        VU_SFI.SF_TMOVI A,
        VU_SFI.SF_TTPMV t,
        VU_SFI.sf_tdteg de,
        VU_SFI.sf_tdtin di,
        VU_SFI.ge_tauxil r,
        VU_SFI.ge_tauxil ce,
        VU_SFI.ge_tauxil i,
        VU_SFI.SF_TTPPA,
        VU_SFI.sf_tplan
    WHERE
        A.movi_tpmv = t.tpmv_tpmv
        AND sf_qmovi.movi_anul_dia(A.movi_fond, A.movi_nromov) <> 'S'
        AND A.MOVI_FOND = de.dteg_fond(+)
        AND A.MOVI_PLAN = de.dteg_plan(+)
        AND A.movi_ctop = de.dteg_ctop(+)
        AND A.MOVI_DIAP_MOVI = de.dteg_movi(+)
        AND de.DTEG_AUXI = ce.auxi_auxi(+)
        AND de.DTEG_BENEFI = r.auxi_auxi(+)
        AND(
            A.movi_clase_oper <> 'C'
            OR t.tpmv_clin = 'RR'
            OR t.tpmv_Clase = 'A'
        )
        AND A.MOVI_FOND = di.dtin_fond(+)
        AND A.MOVI_PLAN = di.dtin_plan(+)
        AND A.movi_ctop = di.dtin_ctop(+)
        AND A.MOVI_DIAP_MOVI = di.dtin_movi(+)
        AND di.DTIN_AUXI = i.auxi_auxi(+)
        AND TPPA_TPPA(+) = plan_TPPA
        AND movi_plan = plan_plan
        AND movi_fond = plan_fond
        AND A.movi_plan = p_contratoinicial_init
        and A.movi_fecmov BETWEEN fecha_inicial_date AND fecha_final_date
    UNION
    ALL
    SELECT
        A.MOVI_FOND codigo_clase,
        plan_descri nombre_cuenta,
        A.movi_suct subcta,
        A.MOVI_DESCRI concepto,
        t.TPMV_DESCRI transaccion,
        MOVI_VALOR valor,
        A.MOVI_PLAN codigo_cuenta,
        TO_CHAR(A.MOVI_FECMOV, 'dd/mm/yyyy') fecha,
        A.MOVI_NROMOV comprobante,
        de.DTEG_FPAG formapago,
        A.MOVI_NROMOV movto,
        ge_qauxil.Nro_Id(A.movi_auxi_fe) Nro_id_FE,
        ge_qauxil.Nombre(ge_qauxil.Nro_Id(A.movi_auxi_fe)) Nombre_FE,
        A.MOVI_TPMV,
        t.TPMV_TPMV tipo,
        A.MOVI_OFIC oficina,
        A.MOVI_USUA usuario,
        CASE
            WHEN A.MOVI_VALOR < 0 THEN NVL(ce.auxi_nit, 0)
            ELSE NVL(i.auxi_nit, 0)
        END cuenta_bancaria,
        r.auxi_nit idbenef,
        de.DTEG_BENEFI_DESCRI benef,
        vu_sfi.alianza_trae_observa(movi_ctop, movi_fecmov, movi_valor) observ,
        TPPA_DESCRI
    FROM
        VU_SFI.sf_tmovi_hist A,
        VU_SFI.SF_TTPMV t,
        VU_SFI.sf_tdteg de,
        VU_SFI.sf_tdtin di,
        VU_SFI.ge_tauxil r,
        VU_SFI.ge_tauxil ce,
        VU_SFI.ge_tauxil i,
        VU_SFI.SF_TTPPA,
        VU_SFI.sf_tplan
    WHERE
        A.movi_tpmv = t.tpmv_tpmv
        AND sf_qmovi.movi_anul_dia(A.movi_fond, A.movi_nromov) <> 'S'
        AND A.MOVI_FOND = de.dteg_fond(+)
        AND A.MOVI_PLAN = de.dteg_plan(+)
        AND A.movi_ctop = de.dteg_ctop(+)
        AND A.MOVI_DIAP_MOVI = de.dteg_movi(+)
        AND de.DTEG_AUXI = ce.auxi_auxi(+)
        AND de.DTEG_BENEFI = r.auxi_auxi(+)
        AND(
            A.movi_clase_oper <> 'C'
            OR t.tpmv_clin = 'RR'
            OR t.tpmv_Clase = 'A'
        )
        AND A.MOVI_PLAN = di.dtin_plan(+)
        AND A.MOVI_FOND = di.dtin_fond(+)
        AND A.movi_ctop = di.dtin_ctop(+)
        AND A.MOVI_DIAP_MOVI = di.dtin_movi(+)
        AND di.DTIN_AUXI = i.auxi_auxi(+)
        AND TPPA_TPPA(+) = plan_TPPA
        AND movi_plan = plan_plan
        AND movi_fond = plan_fond
        AND A.movi_plan = p_contratoinicial_init
        and A.movi_fecmov BETWEEN fecha_inicial_date AND fecha_final_date
    ORDER BY
        fecha DESC;

		
EXCEPTION
    WHEN OTHERS THEN
		DBMS_OUTPUT.PUT_LINE('ERROR');
		DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
		RAISE;
END;
END CN_PConCargaMovContratoO;
/


GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATOO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATOO TO RL_CN
/

GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATOO TO RL_INTRANET
/

