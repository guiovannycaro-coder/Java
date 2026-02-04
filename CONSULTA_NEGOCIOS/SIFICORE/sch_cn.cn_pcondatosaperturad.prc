--
-- CN_PCONDATOSAPERTURAD  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPIFO (Table)
--   SF_TGERE (Table)
--   SF_QPLAN (Package)
--   SF_TDRCL (Table)
--   SF_TPTPL (Table)
--   SF_QPLAN (Synonym)
--   SF_TOFIC (Table)
--   SF_TFDEI (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConDatosAperturaD
(p_contrato_init IN VARCHAR2,
p_fechainicial_init IN VARCHAR2,
p_fechafinal_init IN VARCHAR2,
OUT_CURSOR1 OUT SYS_REFCURSOR)                                                
AS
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ConDatosAperturaD
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ConDatosAperturaD 
    --
OPEN OUT_CURSOR1 FOR 

  SELECT t.ptpl_fdei codigo_persona,i.plan_digito dig,decode(i.plan_gere_pd, NULL, '-', i.plan_gere_pd) codigo_ejecutivo,
 decode(ge.gere_descri, NULL, '-', ge.gere_descri) nombre_ejecutivo,i.plan_fideco fiducia_especial,i.plan_cias empresa, 
 TO_CHAR(i.plan_fecing, 'DD/MM/YYYY') invfeing, TO_CHAR(i.plan_feccan, 'DD/MM/YYYY') fcancela,  i.plan_plan codigo_cuenta,
 i.plan_descri nombre_cuenta,  d.drcl_tele|| '-' || TO_CHAR(d.drcl_ext_tele) tel, d.drcl_nrofax fax, 
 fd.fdei_telefono_movil_1 celu, sf_qplan.trae_dir_ciud(i.plan_fond, i.plan_plan, 'D') direccion_correspon,
 sf_qplan.trae_dir_ciud(i.plan_fond, i.plan_plan, 'C') nombre_ciudad, i.plan_apli_retf retencion_cuenta, i.plan_porc_comi comrend, 
  i.plan_fond codigo_clase,i.plan_usua usucrea,i.plan_porc_rf rete,i.plan_estact estado,o.ofic_descri oficina, 
  pi.pifo_descri plan
FROM 
   VU_SFI.sf_tplan i,
   VU_SFI.sf_tptpl t,
   VU_SFI.sf_tdrcl d,
   VU_SFI.sf_tofic o,
   VU_SFI.sf_tpifo pi,
   VU_SFI.sf_tfdei fd,
   VU_SFI.sf_tgere ge 
WHERE 
   TO_CHAR(i.plan_fecing, 'ddmmyyyy') >= TO_CHAR(to_date(p_fechainicial_init, 'ddmmyyyy'), 'ddmmyyyy') 
AND 
TO_CHAR(i.plan_fecing,'ddmmyyyy')   <= TO_CHAR(to_date(p_fechafinal_init, 'ddmmyyyy'), 'ddmmyyyy') 
AND i.plan_fond = t.ptpl_fond 
AND i.plan_plan = t.ptpl_plan 
AND fd.fdei_fdei = t.ptpl_fdei 
and i.plan_Gere_pd = ge.gere_Gere(+) 
AND t.ptpl_tipo = 'T' 
AND t.ptpl_clas = 'P' 
AND t.ptpl_status = 'A' 
AND i.plan_ofic = o.ofic_ofic(+) 
AND i.plan_fond = pi.pifo_fond(+) 
AND i.plan_pifo = pi.pifo_pifo(+) 
AND t.ptpl_fdei = d.drcl_fdei(+) 
AND t.ptpl_tpdr = d.drcl_tpdr(+);

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConDatosAperturaD;
/


GRANT EXECUTE ON CN_PCONDATOSAPERTURAD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONDATOSAPERTURAD TO RL_CN
/

GRANT EXECUTE ON CN_PCONDATOSAPERTURAD TO RL_INTRANET
/

