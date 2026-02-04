--
-- CN_PCONSUBCUENTACLIENTE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TSPFO (Table)
--   SF_TFOND (Table)
--   SF_VSASC (View)
--
CREATE OR REPLACE PROCEDURE          CN_PConSubCuentaCliente
(p_contrato_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SubCuentaCliente
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SubCuentaCliente
    --
OPEN OUT_CURSOR FOR 

       select sf_vsasc.sasc_fond fondo,sf_tfond.fond_fond clase,
      sf_vsasc.sasc_plan codigo_cuenta, sf_tfond.fond_descri nombre 
 from  
   VU_SFI.sf_vsasc, 
   VU_SFI.sf_tfond, 
   VU_SFI.sf_tspfo 
 where spfo_fond=sasc_fond and  spfo_suct=sasc_suct and
 spfo_pifo=sasc_pifo and sasc_fond = fond_fond
and sasc_plan = p_contrato_init;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConSubCuentaCliente;
/


GRANT EXECUTE ON CN_PCONSUBCUENTACLIENTE TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSUBCUENTACLIENTE TO RL_CN
/

GRANT EXECUTE ON CN_PCONSUBCUENTACLIENTE TO RL_INTRANET
/

