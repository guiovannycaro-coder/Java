--
-- CN_PCONSPORNOMBRES  (Procedure) 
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
CREATE OR REPLACE PROCEDURE  CN_PConsporNombres
(
p_nombre1_init IN VARCHAR2,
p_nombre2_init IN VARCHAR2,
p_apellido1_init IN VARCHAR2,
p_apellido2_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el porNombres
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el porNombres
    --
OPEN OUT_CURSOR FOR 

select 
t.ptpl_plan codigo_cuenta,
 substr(p.fdei_nombre1, 1, 35) nom,
 substr(p.fdei_nombre2, 1, 35) nom2,
 p.fdei_fdei codigo_persona, 
 Decode(t.ptpl_clas, 'P', 'Principal', 'Secundario') clase,
substr(p.fdei_apell1, 1, 35) ape1, substr(p.fdei_apell2, 1, 35) ape2,
 to_char(c.plan_fecing, 'dd/mm/yyyy') fechaa, c.plan_estact estado,
 to_char(c.plan_feccan, 'dd/mm/yyyy') fechac, g.gere_descri ejecutivo, 
substr(sf_qplan.trae_dir_ciud(t.ptpl_fond, t.ptpl_plan, 'D'), 1, 35) dire, 
sf_qplan.trae_dir_ciud(t.ptpl_fond, t.ptpl_plan, 'C') ciu,  d.drcl_tele tele, TPPA_DESCRI 
from 
  VU_SFI.sf_tfdei p, 
  VU_SFI.sf_tptpl t, 
  VU_SFI.sf_tplan c, 
  VU_SFI.sf_tgere g, 
  VU_SFI.sf_tdrcl d,  
  VU_SFI.SF_TTPPA  
where t.ptpl_fdei = p.fdei_fdei and t.ptpl_tipo='T' and t.ptpl_status='A' and 
c.plan_plan=t.ptpl_plan and c.plan_gere_pd = g.gere_gere(+) and t.ptpl_fdei=d.drcl_fdei(+) and t.ptpl_tpdr=d.drcl_tpdr(+)  
and p.fdei_nombre1 like nvl(upper ('%' || p_nombre1_init || '%'),p.fdei_nombre1)
and p.fdei_nombre2 like nvl(upper ('%' || p_nombre2_init || '%' ),p.fdei_nombre2)
and p.fdei_apell1 like nvl(upper ('%' || p_apellido1_init || '%' ),p.fdei_apell1)
and p.fdei_apell2 like nvl(upper ('%' || p_apellido2_init || '%' ),p.fdei_apell2)
and TPPA_TPPA (+)= PLAN_TPPA  order by p.fdei_nombre1,p.fdei_apell1, p.fdei_apell2, c.plan_plan ; 
			 

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsporNombres;
/


GRANT EXECUTE ON CN_PCONSPORNOMBRES TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSPORNOMBRES TO RL_CN
/

GRANT EXECUTE ON CN_PCONSPORNOMBRES TO RL_INTRANET
/

