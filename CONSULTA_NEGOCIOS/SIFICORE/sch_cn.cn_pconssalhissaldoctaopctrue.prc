--
-- CN_PCONSSALHISSALDOCTAOPCTRUE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TSCIN (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConsSalHisSaldoCtaOpcTrue (
    p_encargo_init IN VARCHAR2,
	p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
	p_subcta_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SalHisSaldoCtaOpcTrue
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SalHisSaldoCtaOpcTrue
    --
    OPEN OUT_CURSOR FOR
	
	 select to_char(scin_feccie,'dd/mm/yyyy') Fecha, scin_plan Cuenta, scin_suct SubCuenta, scin_opin Opcion, 
	 to_char(scin_SALDO,'999,999,999,999.99') Saldo_Capital, SCIN_RENDNETO_DIA Rendimientos_Netos, 
	 SCIN_RETEFTE_REND_DIA Retencion, SCIN_COMISION_DIA Comision, SCIN_SAL_CNTG saldo_contingente from sf_tscin
     where scin_plan = p_encargo_init
     and scin_feccie >= to_date('' || p_fechaini_init || '', 'ddmmyyyy') 
	 and scin_feccie <= to_date('' || p_fechafin_init || '', 'ddmmyyyy') order by scin_suct;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsSalHisSaldoCtaOpcTrue;
/


GRANT EXECUTE ON CN_PCONSSALHISSALDOCTAOPCTRUE TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSSALHISSALDOCTAOPCTRUE TO RL_CN
/

