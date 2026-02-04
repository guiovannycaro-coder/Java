--
-- CN_PCONSDATOSGENERALESAPERTURA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TGERE (Table)
--   SF_QPLAN (Package)
--   SF_QPLAN (Synonym)
--   SF_TOFIC (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConsDatosGeneralesApertura
(
p_contrato_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosGeneralesApertura
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosGeneralesApertura
    --
OPEN OUT_CURSOR FOR  

   select 
   plan_feccan fecancel,
   substr(plan_descri, 1, 60) inversionista,
   plan_estact estado, to_char(plan_fecing, 'YYYY/MM/DD') ingreso,
   sf_qplan.trae_dir_ciud(plan_fond, plan_plan, 'D') direc,
   sf_qplan.trae_dir_ciud(plan_fond, plan_plan, 'C') ciudad,
   ofic_descri codigo_sucursal,
   gere_descri codigo_ejecutivo,plan_fideco Fiducia_especial,
   plan_cias empresa
   from VU_SFI.sf_tplan, VU_SFI.SF_TOFIC, VU_SFI.sf_tgere
    where plan_plan = p_contrato_init and plan_ofic = ofic_ofic(+) and plan_gere_pd = gere_gere(+);

  EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END CN_PConsDatosGeneralesApertura;
/


GRANT EXECUTE ON CN_PCONSDATOSGENERALESAPERTURA TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDATOSGENERALESAPERTURA TO RL_CN
/

GRANT EXECUTE ON CN_PCONSDATOSGENERALESAPERTURA TO RL_INTRANET
/

