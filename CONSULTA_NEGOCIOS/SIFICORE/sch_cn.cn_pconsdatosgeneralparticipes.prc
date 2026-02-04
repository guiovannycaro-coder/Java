--
-- CN_PCONSDATOSGENERALPARTICIPES  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPTPL (Table)
--   SF_TFDEI (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConsDatosGeneralParticipes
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosGeneralParticipes
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosGeneralParticipes
    --
OPEN OUT_CURSOR FOR  

select p.ptpl_fdei rela,c.fdei_nombre nombre,Decode(p.ptpl_clas,'P','Principal','Secundario') tipo
 from VU_SFI.sf_tptpl p,VU_SFI.sf_tfdei c 
 where p.ptpl_plan = p_contrato_init and p.ptpl_tipo='T' and p.ptpl_status ='A' and c.fdei_fdei = p.ptpl_fdei;
 
  EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END CN_PConsDatosGeneralParticipes;
/


GRANT EXECUTE ON CN_PCONSDATOSGENERALPARTICIPES TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDATOSGENERALPARTICIPES TO RL_CN
/

GRANT EXECUTE ON CN_PCONSDATOSGENERALPARTICIPES TO RL_INTRANET
/

