--
-- CN_PCONCONTRATOMOVKARDEX  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_VSAAP (View)
--
CREATE OR REPLACE PROCEDURE CN_PConContratoMovKardex (
    p_fondo_init IN VARCHAR2,
    p_cuenta_init IN VARCHAR2,
    p_clase_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ContratoMovKardex
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ContratoMovKardex
    --
    OPEN OUT_CURSOR FOR
	
    SELECT
        SAAP_suct subcta,
        to_char(SAAP_fecha_apor, 'dd/mm/yyyy') fecha_aporte,
        SAAP_NROMOV_APOR nro,
        SAAP_valor valor_aporte,
        SAAP_RETE_CONTG_APORTES retefte_conting,
        SAAP_SALDO_RENDI valor_rdmto,
        SAAP_SALDO saldo_aporte,
        SAAP_RETE_CONTG_SALDO saldo_retefte,
        months_between(SYSDATE, saap_fecha_apor) meses
    FROM
        vu_sfi.SF_VSAAP
    WHERE
        saap_fond = p_fondo_init
        AND saap_plan = p_cuenta_init
    ORDER BY
        saap_suct,
        saap_fecha_apor;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConContratoMovKardex;
/


GRANT EXECUTE ON CN_PCONCONTRATOMOVKARDEX TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCONTRATOMOVKARDEX TO RL_CN
/

GRANT EXECUTE ON CN_PCONCONTRATOMOVKARDEX TO RL_INTRANET
/

