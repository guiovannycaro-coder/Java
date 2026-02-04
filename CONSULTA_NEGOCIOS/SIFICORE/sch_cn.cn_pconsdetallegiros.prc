--
-- CN_PCONSDETALLEGIROS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TPROG (Table)
--   GE_TAUXIL (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConsDetalleGiros
(
p_cedula_init IN VARCHAR2,
p_encargo_init IN VARCHAR2,
p_auxi_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DetalleGiros
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DetalleGiros
    --
OPEN OUT_CURSOR FOR 

 select prog_plan encargo_giro_programado, (TO_CHAR(prog_fec_asi, 'dd/mm/yyyy')) fecha_giro, prog_valor valor 
 from 
   VU_SFI.sf_tprog, 
   VU_SFI.ge_tauxil 
 where
   (auxi_nit = p_cedula_init or prog_plan =p_encargo_init) and prog_acti = 'N' and prog_benef = p_auxi_init and 
  prog_fec_asi >= (TO_DATE (TO_CHAR (SYSDATE, 'dd/mm/yyyy'), 'dd/mm/yyyy')-15);
  

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsDetalleGiros;
/


GRANT EXECUTE ON CN_PCONSDETALLEGIROS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSDETALLEGIROS TO RL_CN
/

GRANT EXECUTE ON CN_PCONSDETALLEGIROS TO RL_INTRANET
/

