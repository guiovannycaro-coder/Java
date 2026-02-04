--
-- CN_PMOVIMIENTOCIUDADCIU  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   ALIANZA_APOR_RETI (Function)
--   SF_TPLAN (Synonym)
--   SF_TACDI (Synonym)
--
CREATE OR REPLACE PROCEDURE   CN_PMovimientoCiudadCiu (
p_fechaInicial_init IN VARCHAR2,
	p_fechaFinal_init IN VARCHAR2,
	p_ejecutivo_init IN VARCHAR2,
    p_ciudad_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR

select plan_plan contrato, plan_descri nomxxinv, to_char(plan_fecing, 'DDMMYYYY') fechai, plan_estact flacance,
 to_char(plan_feccan, 'DDMMYYYY') fechac, to_char((a.acdi_saldo),'999,999,999,999.99') salant, 
 to_char(vu_sfi.alianza_apor_reti(plan_fond,plan_plan,a.acdi_feccie+1,n.acdi_feccie),'999,999,999,999.99') movi, 
 to_char((n.acdi_saldo),'999,999,999,999.99') saldo 
 from sf_tplan, sf_tacdi a, sf_tacdi n 
where plan_gere_pd = to_number(p_ejecutivo_init)  and plan_ofic = p_ciudad_init  and plan_fond not in (842,550,750,701,480,450,650,850) and 
plan_fond=a.acdi_fond and plan_plan=a.acdi_plan and a.acdi_feccie = to_date(p_fechaInicial_init,'DDMMYYYY')-1 and 
plan_fond=n.acdi_fond and plan_plan=n.acdi_plan and n.acdi_feccie = to_date(p_fechaFinal_init,'DDMMYYYY') order by contrato;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PMovimientoCiudadCiu;
/


