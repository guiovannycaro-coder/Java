--
-- CN_PCORTESINCIUDAD  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QPLAN (Package)
--   SF_QPLAN (Synonym)
--   SF_TDRCL (Synonym)
--   SF_TPTPL (Synonym)
--   SF_TPLAN (Synonym)
--   SF_TCOPL (Synonym)
--
CREATE OR REPLACE PROCEDURE  CN_PCorteSinCiudad
(
p_fecha_init IN VARCHAR2,
p_ejecutivo_init IN VARCHAR2,
p_ciudad_init IN VARCHAR2,
OUT_CURSOR OUT SYS_REFCURSOR)                                                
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el CorteSinCiudad
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el CorteSinCiudad
    --
OPEN OUT_CURSOR FOR 

select plan_plan contrato, plan_descri nomxxinv, to_char(plan_fecing, 'ddmmyyyy') fechai, plan_estact flacance, 
to_char(plan_feccan, 'ddmmyyyy') fechac, to_char(NVL(sf_qplan.Saldo_fecha(plan_fond,plan_plan,NULL,
to_date(p_fecha_init,'ddmmyyyy')),0),'999,999,999,999.99') saldo, to_char(copl_vcomision,'999,999,999,999.99') com,
substr(sf_qplan.trae_dir_ciud(plan_fond,plan_plan,'D') ,1,40) direc,sf_qplan.trae_dir_ciud(plan_fond,plan_plan,'C') ciufcoxx,
drcl_tele telper1f, drcl_celular telper2f, plan_ofic flaxciud 
from sf_tplan, sf_tptpl, sf_tdrcl, sf_tcopl 
where plan_gere_pd = p_ejecutivo_init and plan_fond=ptpl_fond and plan_fond not in (842,550,750,701,480,450,650,850) and
plan_fond=ptpl_fond and plan_plan=ptpl_plan and ptpl_tipo='T' and ptpl_clas='P' and ptpl_status='A' and ptpl_fdei=drcl_fdei(+) and 
ptpl_tpdr=drcl_tpdr(+) and copl_fond(+)=plan_fond and copl_plan(+)=plan_plan and 
copl_feccie(+) = to_date(p_fecha_init,'ddmmyyyy') order by contrato;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PCorteSinCiudad;
/


GRANT EXECUTE ON CN_PCORTESINCIUDAD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCORTESINCIUDAD TO RL_CN
/

