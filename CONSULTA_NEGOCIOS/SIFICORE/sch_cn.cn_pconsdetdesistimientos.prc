--
-- CN_PCONSDETDESISTIMIENTOS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPTPL (Table)
--   GE_TFPAGO (Table)
--   GE_TAUXIL (Table)
--   FD_TCDIM (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConsDetDesistimientos(
p_cedula_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DetDesistimientos
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DetDesistimientos
    --
OPEN OUT_CURSOR FOR 

select 
a.cdim_fdei_canc num_titular_traslado,
c.auxi_descri titular_traslado, 
a.cdim_fdei_canc_fpag tipo,
d.fpag_descri tipo_traslado,
a.cdim_observa observacion, 
a.cdim_fdei_plan_tr encargo_traslado, 
a.cdim_fdei_fond_tr fondo_traslado, 
a.cdim_fdei_cta cuenta_traslado,
 a.cdim_fdei_tcta tipo_cuenta 
from 
  VU_SFI.fd_tcdim a, 
  VU_SFI.sf_tptpl b, 
  VU_SFI.ge_tauxil c, 
  VU_SFI.ge_tfpago d  
where a.cdim_sf_fond= b.ptpl_fond and a.cdim_sf_plan= b.ptpl_plan  and c.auxi_nit = b.ptpl_fdei and d.fpag_fpag = a.cdim_fdei_canc_fpag  
and c.auxi_nit = a.cdim_fdei_canc and c.auxi_nit= p_cedula_init;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsDetDesistimientos;
/


GRANT EXECUTE ON CN_PCONSDETDESISTIMIENTOS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDETDESISTIMIENTOS TO RL_CN
/

GRANT EXECUTE ON CN_PCONSDETDESISTIMIENTOS TO RL_INTRANET
/

