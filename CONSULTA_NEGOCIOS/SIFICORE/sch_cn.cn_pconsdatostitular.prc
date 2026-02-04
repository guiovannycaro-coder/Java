--
-- CN_PCONSDATOSTITULAR  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TGRIM (Table)
--   SF_TPTPL (Table)
--   SF_TTPPA (Table)
--   SF_TFDEI (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConsDatosTitular
(
p_codigoClase_init IN VARCHAR2,
p_codigoCuenta_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosTitular
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosTitular
    --
OPEN OUT_CURSOR FOR 

 select decode(p.ptpl_clas,'P','Principal','Secundario') tipo,
   c.fdei_nombre1 nombre1,
   c.fdei_nombre2 nombre2,
   c.fdei_apell1 apell1,
   c.fdei_apell2 apell2,
   p.ptpl_fdei rela, 
   to_char(p.ptpl_grim)||'-'||g.grim_descri grupo, decode(ptpl_status,'A','Activo','Inactivo') estado,
   fdei_feccre f1, fdei_usua u1, FDEI_FECCDAT fc,
   FDEI_USUACDAT uc,FDEI_USUAMOD um, 
   FDEI_FECMOD fm, FDEI_FECACT fa, FDEI_USUACDAT ua, TPPA_DESCRI 
   from 
    VU_SFI.sf_tptpl p,
    VU_SFI.sf_tfdei c, 
    VU_SFI.sf_tgrim g , 
    VU_SFI.sf_tplan, 
    VU_SFI.SF_TTPPA 
   where p.ptpl_fond= p_codigoClase_init 
   and p.ptpl_plan = p_codigoCuenta_init
   and p.ptpl_fdei = c.fdei_fdei 
   and p.ptpl_fond = g.grim_fond(+) 
   and p.ptpl_grim = g.grim_grim(+) 
   and TPPA_TPPA (+)= PLAN_TPPA 
   and plan_plan = ptpl_plan;
   
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsDatosTitular;
/


GRANT EXECUTE ON CN_PCONSDATOSTITULAR TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDATOSTITULAR TO RL_CN
/

GRANT EXECUTE ON CN_PCONSDATOSTITULAR TO RL_INTRANET
/

