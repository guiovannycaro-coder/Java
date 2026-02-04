--
-- CN_PCONCARGAMOVCONTRATOSIE  (Procedure) 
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
CREATE OR REPLACE PROCEDURE CN_PConCargaMovContratoSIE (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ConCargaMovContratoSIE
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ConCargaMovContratoSIE
    --
  OPEN OUT_CURSOR FOR
  
select a.MOVI_FOND codigo_clase, plan_descri nombre_cuenta,a.movi_suct subcta, a.MOVI_DESCRI concepto, t.TPMV_DESCRI transaccion, MOVI_VALOR valor, a.MOVI_PLAN codigo_cuenta, 
 TO_CHAR(a.MOVI_FECMOV, 'dd/mm/yyyy') fecha, a.MOVI_NROMOV comprobante,
                         de.DTEG_FPAG formapago, a.MOVI_NROMOV movto,ge_qauxil.Nro_Id(a.movi_auxi_fe) Nro_id_FE, ge_qauxil.Nombre(ge_qauxil.Nro_Id(a.movi_auxi_fe)) Nombre_FE,
						 a.MOVI_TPMV, t.TPMV_TPMV tipo, a.MOVI_OFIC oficina,a.MOVI_USUA usuario, 
                        CASE when a.MOVI_VALOR < 0 then NVL(ce.auxi_nit,0) else NVL(i.auxi_nit,0) end cuenta_bancaria, r.auxi_nit idbenef, 
						de.DTEG_BENEFI_DESCRI benef, vu_sfi.alianza_trae_observa(movi_ctop,movi_fecmov, movi_valor) observ,
                         TPPA_DESCRI 
						 from 
						 VU_SFI.SF_TMOVI a, 
						 VU_SFI.SF_TTPMV t, 
						 VU_SFI.sf_tdteg de, 
						 VU_SFI.sf_tdtin di, 
						 VU_SFI.ge_tauxil r,
						 VU_SFI.ge_tauxil ce, 
						 VU_SFI.ge_tauxil i , 
						 VU_SFI.SF_TTPPA, 
						 VU_SFI.sf_tplan 
						 where 
						 a.movi_tpmv = t.tpmv_tpmv 
						AND sf_qmovi.movi_anul_dia(a.movi_fond,a.movi_nromov) <> 'S' 
                        and a.MOVI_FOND = de.dteg_fond(+) 
						and a.MOVI_PLAN = de.dteg_plan(+) 
						and a.movi_suct = de.dteg_suct(+) 
						and a.movi_ctop = de.dteg_ctop(+) 
						and a.MOVI_DIAP_MOVI=de.dteg_movi(+) 
						and de.DTEG_AUXI=ce.auxi_auxi(+) and 
                        de.DTEG_BENEFI = r.auxi_auxi(+) 
						and ( a.movi_clase_oper <> 'C' or t.tpmv_clin = 'RR' or t.tpmv_Clase = 'A' ) 
						AND a.MOVI_FOND = di.dtin_fond(+) 
						and a.MOVI_PLAN = di.dtin_plan(+) 
						and a.movi_suct = di.dtin_suct(+) 
                        and a.movi_ctop = di.dtin_ctop(+) 
						and a.MOVI_DIAP_MOVI=di.dtin_movi(+) 
						and di.DTIN_AUXI = i.auxi_auxi(+) 
						and TPPA_TPPA (+)= plan_TPPA and movi_plan = plan_plan 
						and movi_fond = plan_fond 
                        and a.movi_plan = p_contratoinicial_init 
						and to_char(a.movi_fecmov,'yyyymmdd') between to_char(to_date(p_fechainicial_init,'DDMMYYYY'),'ddmmyyyy') 
						and to_char(to_date(p_fechafinal_init ,'DDMMYYYY'),'ddmmyyyy')
                         union all 
						 select a.MOVI_FOND codigo_clase,plan_descri nombre_cuenta, a.movi_suct subcta, a.MOVI_DESCRI concepto, t.TPMV_DESCRI transaccion, 
						 MOVI_VALOR valor, a.MOVI_PLAN codigo_cuenta,  TO_CHAR(a.MOVI_FECMOV, 'dd/mm/yyyy') fecha, 
                         a.MOVI_NROMOV comprobante, de.DTEG_FPAG formapago, a.MOVI_NROMOV movto,ge_qauxil.Nro_Id(a.movi_auxi_fe)
						 Nro_id_FE,ge_qauxil.Nombre(ge_qauxil.Nro_Id(a.movi_auxi_fe)) Nombre_FE, a.MOVI_TPMV,
                         t.TPMV_TPMV tipo, a.MOVI_OFIC oficina,a.MOVI_USUA usuario, CASE when a.MOVI_VALOR < 0 then NVL(ce.auxi_nit,0) else NVL(i.auxi_nit,0) 
						 end cuenta_bancaria, r.auxi_nit idbenef, de.DTEG_BENEFI_DESCRI benef,
                         vu_sfi.alianza_trae_observa(movi_ctop,movi_fecmov, movi_valor) observ , TPPA_DESCRI 
						 from 
						 VU_SFI.sf_tmovi_hist a, 
						 VU_SFI.SF_TTPMV t, 
						 VU_SFI.sf_tdteg de, 
						 VU_SFI.sf_tdtin di, 
						 VU_SFI.ge_tauxil r,
						 VU_SFI.ge_tauxil ce, 
						 VU_SFI.ge_tauxil i , 
						 VU_SFI.SF_TTPPA,
						 VU_SFI.sf_tplan 
						 where 
						 a.movi_tpmv = t.tpmv_tpmv 
						 AND sf_qmovi.movi_anul_dia(a.movi_fond,a.movi_nromov) <> 'S' 
						 and a.MOVI_FOND = de.dteg_fond(+) 
						 and a.MOVI_PLAN = de.dteg_plan(+) 
						 and a.movi_suct = de.dteg_suct(+) 
						 and a.movi_ctop = de.dteg_ctop(+) 
						 and a.MOVI_DIAP_MOVI=de.dteg_movi(+) 
						 and de.DTEG_AUXI=ce.auxi_auxi(+) 
						 and de.DTEG_BENEFI = r.auxi_auxi(+) 
						 and ( a.movi_clase_oper <> 'C' or t.tpmv_clin = 'RR' or t.tpmv_Clase = 'A' ) 
                        and a.MOVI_PLAN = di.dtin_plan(+) 
						AND a.MOVI_FOND = di.dtin_fond(+) 
						and a.movi_suct = di.dtin_suct(+) 
						and a.movi_ctop = di.dtin_ctop(+) 
						and a.MOVI_DIAP_MOVI=di.dtin_movi(+) 
						and di.DTIN_AUXI = i.auxi_auxi(+) 
                        and TPPA_TPPA (+)= plan_TPPA 
						and movi_plan = plan_plan 
						and movi_fond = plan_fond 
						and 1 = 0 
						and a.movi_plan = p_contratoinicial_init  
						and to_char(a.movi_fecmov,'ddmmyyyy') 
						between to_char(to_date(p_fechainicial_init ,'DDMMYYYY'),'ddmmyyyy')
                         and to_char(to_date(p_fechafinal_init ,'YYYYMMDD'),'yyyymmdd') order by fecha desc;
						 
						 EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConCargaMovContratoSIE;
/


GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATOSIE TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATOSIE TO RL_CN
/

GRANT EXECUTE ON CN_PCONCARGAMOVCONTRATOSIE TO RL_INTRANET
/

