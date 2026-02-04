--
-- CN_PCONCARGAMOVCONTRATODRAN  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QMOVI (Package)
--   ALIANZA_TRAE_OBSERVA (Function)
--   GE_QAUXIL (Package)
--   SF_TMOVI_HIST (Synonym)
--   SF_QMOVI (Synonym)
--   GE_QAUXIL (Synonym)
--   SF_TTPPA (Synonym)
--   SF_TMOVI (Synonym)
--   SF_TTPMV (Synonym)
--   SF_TPLAN (Synonym)
--   SF_TDTIN (Synonym)
--   SF_TDTEG (Synonym)
--   GE_TAUXIL (Synonym)
--
CREATE OR REPLACE PROCEDURE          CN_PConCargaMovContratoDRan (
    p_contratoinicial_init IN VARCHAR2,
    p_contratofinal_init IN VARCHAR2,
    p_fechainicial_init IN VARCHAR2,
    p_fechafinal_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS 
BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ConCargaMovContratoDRAN
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ConCargaMovContratoDRAN
    --

DECLARE
--convierte las fechas de texto a date
fecha_inicial_date date := to_date(p_fechainicial_init, 'DDMMYYYY');
fecha_final_date date := to_date(p_fechafinal_init, 'DDMMYYYY');
BEGIN
    OPEN OUT_CURSOR FOR

		                select a.MOVI_FOND codigo_clase,plan_descri nombre_cuenta, a.movi_suct subcta, a.MOVI_DESCRI concepto, t.TPMV_DESCRI transaccion, MOVI_VALOR valor, a.MOVI_PLAN codigo_cuenta,  TO_CHAR(a.MOVI_FECMOV, 'dd/mm/yyyy') fecha , 
                        a.MOVI_NROMOV comprobante, de.DTEG_FPAG formapago, a.MOVI_NROMOV movto, ge_qauxil.Nro_Id(a.movi_auxi_fe) Nro_id_FE, ge_qauxil.Nombre(ge_qauxil.Nro_Id(a.movi_auxi_fe)) Nombre_FE, a.MOVI_TPMV,
                         t.TPMV_TPMV tipo, a.MOVI_OFIC oficina, a.MOVI_USUA usuario, CASE when a.MOVI_VALOR < 0 then NVL(ce.auxi_nit,0) else NVL(i.auxi_nit, 0) end cuenta_bancaria, r.auxi_nit idbenef, de.DTEG_BENEFI_DESCRI benef,
                         vu_sfi.alianza_trae_observa(movi_ctop, movi_fecmov, movi_valor) observ, TPPA_DESCRI from SF_TMOVI a, SF_TTPMV t, sf_tdteg de, sf_tdtin di, ge_tauxil r, ge_tauxil ce, ge_tauxil i, SF_TTPPA,
                         sf_tplan where a.movi_tpmv = t.tpmv_tpmv AND sf_qmovi.movi_anul_dia(a.movi_fond, a.movi_nromov) <> 'S' and a.MOVI_FOND = de.dteg_fond(+) and a.MOVI_PLAN = de.dteg_plan(+) and
                         a.movi_ctop = de.dteg_ctop(+) and a.MOVI_DIAP_MOVI = de.dteg_movi(+) and de.DTEG_AUXI = ce.auxi_auxi(+) and de.DTEG_BENEFI = r.auxi_auxi(+) and(a.movi_clase_oper <> 'C' or t.tpmv_clin = 'RR'
                        or t.tpmv_Clase = 'A') AND a.MOVI_FOND = di.dtin_fond(+) and a.MOVI_PLAN = di.dtin_plan(+) and a.movi_ctop = di.dtin_ctop(+) and a.MOVI_DIAP_MOVI = di.dtin_movi(+) and 
                        di.DTIN_AUXI = i.auxi_auxi(+) and TPPA_TPPA(+)= plan_TPPA and movi_plan = plan_plan and movi_fond = plan_fond
                        and a.movi_plan = p_contratoinicial_init 
                          and a.movi_plan = p_fechafinal_init 
                        and a.movi_fecmov between fecha_inicial_date
                        and fecha_final_date
                        union all 
                        select a.MOVI_FOND codigo_clase,plan_descri nombre_cuenta, a.movi_suct subcta, a.MOVI_DESCRI concepto, t.TPMV_DESCRI transaccion, MOVI_VALOR valor, a.MOVI_PLAN codigo_cuenta,  TO_CHAR(a.MOVI_FECMOV, 'yyyy/mm/dd') fecha, 
                         a.MOVI_NROMOV comprobante, de.DTEG_FPAG formapago, a.MOVI_NROMOV movto, ge_qauxil.Nro_Id(a.movi_auxi_fe) Nro_id_FE, ge_qauxil.Nombre(ge_qauxil.Nro_Id(a.movi_auxi_fe)) Nombre_FE, 
                        a.MOVI_TPMV, t.TPMV_TPMV tipo, a.MOVI_OFIC oficina, a.MOVI_USUA usuario, CASE when a.MOVI_VALOR < 0 then NVL(ce.auxi_nit,0) else NVL(i.auxi_nit, 0) end cuenta_bancaria, r.auxi_nit idbenef,
                         de.DTEG_BENEFI_DESCRI benef, vu_sfi.alianza_trae_observa(movi_ctop, movi_fecmov, movi_valor) observ , TPPA_DESCRI from sf_tmovi_hist a, SF_TTPMV t, sf_tdteg de, sf_tdtin di, ge_tauxil r,
                        ge_tauxil ce, ge_tauxil i, SF_TTPPA, sf_tplan where a.movi_tpmv = t.tpmv_tpmv AND sf_qmovi.movi_anul_dia(a.movi_fond, a.movi_nromov) <> 'S' and a.MOVI_FOND = de.dteg_fond(+) and
                         a.MOVI_PLAN = de.dteg_plan(+) and a.movi_ctop = de.dteg_ctop(+) and a.MOVI_DIAP_MOVI = de.dteg_movi(+) and de.DTEG_AUXI = ce.auxi_auxi(+) and de.DTEG_BENEFI = r.auxi_auxi(+)
                         and(a.movi_clase_oper <> 'C' or t.tpmv_clin = 'RR' or t.tpmv_Clase = 'A') and a.MOVI_PLAN = di.dtin_plan(+) AND a.MOVI_FOND = di.dtin_fond(+) and a.movi_ctop = di.dtin_ctop(+) 
                        and a.MOVI_DIAP_MOVI = di.dtin_movi(+) and di.DTIN_AUXI = i.auxi_auxi(+) and TPPA_TPPA(+)= plan_TPPA and movi_plan = plan_plan and movi_fond = plan_fond and 1 = 0 
                        and a.movi_plan = p_contratoinicial_init
                          and a.movi_plan = p_fechafinal_init 
                        and to_char(a.movi_fecmov,'ddmmyyyy') between  fecha_inicial_date
                        and fecha_final_date
                        order by fecha desc;

EXCEPTION
    WHEN OTHERS THEN 
		DBMS_OUTPUT.PUT_LINE('ERROR');
		DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
		RAISE;
END;
END CN_PConCargaMovContratoDRan;
/


GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATODRAN TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATODRAN TO RL_CN
/

