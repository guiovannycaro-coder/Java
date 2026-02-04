--
-- CN_PCONSUBCUENTARELACIONADAS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   GE_TBANC (Table)
--   SF_TCUPL (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConSubCuentaRelacionadas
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SubCuentaRelacionadas
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SubCuentaRelacionadas
    --
OPEN OUT_CURSOR FOR 
        select c.cupl_cta nro_cuenta,c.cupl_banc codigo_financiera, b.banc_descri nombre_banco,
             c.cupl_tcta tipo_deposito, c.cupl_terc id_beneficiario, 
             decode(c.cupl_tipo,'C','Cuenta','E','Encargo','O') tipo, 
             substr(c.CUPL_TERC_DESCRI,1,30) bene, c.CUPL_PLAN_TR trasla  
             from 
			   VU_SFI.sf_tcupl c, 
			   VU_SFI.ge_tbanc b  
             where c.cupl_plan = p_contrato_init and cupl_estado='A' and c.cupl_banc = b.banc_banc(+) 
             AND CUPL_USUACREA not in ('BD_PORTAL') ;
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConSubCuentaRelacionadas;
/


GRANT EXECUTE ON CN_PCONSUBCUENTARELACIONADAS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSUBCUENTARELACIONADAS TO RL_CN
/

GRANT EXECUTE ON CN_PCONSUBCUENTARELACIONADAS TO RL_INTRANET
/

