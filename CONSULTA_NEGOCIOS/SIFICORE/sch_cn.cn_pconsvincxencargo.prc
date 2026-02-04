--
-- CN_PCONSVINCXENCARGO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   FD_TUMIM (Table)
--   FD_TVIIM (Table)
--   FD_TUNIM (Table)
--
CREATE OR REPLACE PROCEDURE           CN_PConsVincXEncargo
(p_cedula_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el VincXEncargo
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el VincXEncargo
    --
OPEN OUT_CURSOR FOR 

select vin.viim_viim num_vinculacion,vin.viim_estado estado_vinculacion,
uni.unim_descri unidad, uni.unim_valor valor_unidad,vin.viim_genbarrido barrido 
from VU_SFI.fd_tviim vin, VU_SFI.fd_tunim uni, VU_SFI.fd_tumim um 
where vin.viim_plan = p_cedula_init and vin.viim_viim = um.umim_viim and um.umim_unim = uni.unim_unim;
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsVincXEncargo;
/


GRANT EXECUTE ON CN_PCONSVINCXENCARGO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSVINCXENCARGO TO RL_CN
/

GRANT EXECUTE ON CN_PCONSVINCXENCARGO TO RL_INTRANET
/

