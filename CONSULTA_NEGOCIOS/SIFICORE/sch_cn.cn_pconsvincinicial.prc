--
-- CN_PCONSVINCINICIAL  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   FD_TPYIM (Table)
--   FD_TUMIM (Table)
--   FD_TVIIM (Table)
--   FD_TCLIM (Table)
--   FD_TUNIM (Table)
--
CREATE OR REPLACE PROCEDURE           CN_PConsVincInicial
(p_codigo_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el VincInicial
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el VincInicial
    --
OPEN OUT_CURSOR FOR 

select 
fd_tclim.clim_viim numVinculacion,viim_plan encargo, clim_pyim codProyecto, Decode(clim_clase,'P','Principal','S','Secundario') tipo_adq,
pyim_descri proyecto, pyim_operweb manejaWeb,
unim_codigo unidad, unim_descri descripcionUnidad, 
unim_valor valorUnidad 
from VU_SFI.fd_tclim, VU_SFI.fd_tviim, VU_SFI.fd_tpyim, VU_SFI.fd_tunim, VU_SFI.fd_tumim
where clim_fdei = p_codigo_init and clim_pyim = pyim_pyim and viim_pyim = pyim_pyim  
and clim_estado = 'A' and clim_viim = viim_viim and unim_pyim = pyim_pyim 
and viim_viim= umim_viim and unim_pyim = umim_pyim and umim_unim = unim_unim;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END  CN_PConsVincInicial;
/


GRANT EXECUTE ON CN_PCONSVINCINICIAL TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSVINCINICIAL TO RL_CN
/

GRANT EXECUTE ON CN_PCONSVINCINICIAL TO RL_INTRANET
/

