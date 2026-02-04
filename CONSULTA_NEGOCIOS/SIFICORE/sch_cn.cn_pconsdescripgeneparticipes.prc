--
-- CN_PCONSDESCRIPGENEPARTICIPES  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConsDescripGeneParticipes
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DescripGeneParticipes
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DescripGeneParticipes
    --
OPEN OUT_CURSOR FOR  

  select plan_descri 
  from  VU_SFI.sf_tplan 
 where plan_plan = p_contrato_init;


  EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END CN_PConsDescripGeneParticipes;
/


GRANT EXECUTE ON CN_PCONSDESCRIPGENEPARTICIPES TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDESCRIPGENEPARTICIPES TO RL_CN
/

GRANT EXECUTE ON CN_PCONSDESCRIPGENEPARTICIPES TO RL_INTRANET
/

