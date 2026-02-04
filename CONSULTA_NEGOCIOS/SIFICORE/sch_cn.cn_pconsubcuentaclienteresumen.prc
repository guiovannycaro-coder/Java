--
-- CN_PCONSUBCUENTACLIENTERESUMEN  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TSPFO (Table)
--   SF_TFOND (Table)
--   SF_QSUBCUENTA (Package)
--   ALIANZA_OPCION_SUBCTA (Function)
--   ALIANZA_SIN_CONSOLIDAR (Function)
--   SF_VSASC (View)
--   SF_QSUBCUENTA (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConSubCuentaClienteResumen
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SubCuentaClienteResumen
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SubCuentaClienteResumen
    --
OPEN OUT_CURSOR FOR 

 select 
  sasc_fond fondo, sasc_plan codigo_cuenta, sasc_suct sub, to_char(sasc_suct)||'-'||substr(sasc_suct_descri,1,30) nomsub, 
  sasc_pifo plan, NVL(SF_QSUBCUENTA.Saldo_InvEsp(sasc_fond,sasc_plan,sasc_suct,sasc_pifo,SYSDATE),0) especi, SASC_SALDO 
  sasc_pifo, NVL(vu_sfi.alianza_opcion_subcta(sasc_fond,sasc_plan,sasc_suct),0) especi, (SASC_SALDO) saldo, SASC_CTRL_CANCELACION salcontrol, 
  (SASC_SALDO_CANJE) canje, (SASC_GMF_RETIRA) gmf, (SASC_RETE_CONTG_SIN_LIBERAR) conting,
  (SASC_RETE_FUENTE_RETIRA) retrendi, (SASC_TOTAL_RESERVADO) reserva,
  vu_sfi.alianza_sin_consolidar(sasc_fond, sasc_plan, sasc_suct) sinconsol,
  (SASC_SALDO_DISPONIBLE) dispo, (spfo_ret_apo) retparcial  
  from 
    VU_SFI.sf_vsasc, 
    VU_SFI.sf_tfond, 
    VU_SFI.sf_tspfo 
  where
  spfo_fond=sasc_fond 
  and spfo_suct=sasc_suct 
  and spfo_pifo=sasc_pifo 
  and sasc_fond = fond_fond 
  and sasc_plan = p_contrato_init
  ORDER BY sasc_fond, sasc_plan, sasc_suct;
  

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConSubCuentaClienteResumen;
/


GRANT EXECUTE ON CN_PCONSUBCUENTACLIENTERESUMEN TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSUBCUENTACLIENTERESUMEN TO RL_CN
/

GRANT EXECUTE ON CN_PCONSUBCUENTACLIENTERESUMEN TO RL_INTRANET
/

