--
-- CN_PCONSDATOSEJECUTIVO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TGERE (Synonym)
--
CREATE OR REPLACE PROCEDURE  CN_PConsDatosEjecutivo
(
p_ejecutivo_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosEjecutivo
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosEjecutivo
    --
OPEN OUT_CURSOR FOR 

select gere_descri nombreje, gere_codigo cod  from sf_tgere where gere_gere = p_ejecutivo_init;

			 
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsDatosEjecutivo;
/


GRANT EXECUTE ON CN_PCONSDATOSEJECUTIVO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDATOSEJECUTIVO TO RL_CN
/

