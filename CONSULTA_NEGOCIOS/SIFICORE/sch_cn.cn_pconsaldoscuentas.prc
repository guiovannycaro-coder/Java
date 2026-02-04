--
-- CN_PCONSALDOSCUENTAS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   GE_TBANC (Table)
--   SF_TCUPL (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConSaldosCuentas (
    p_contratoinicial_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SaldosCuentas 
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SaldosCuentas 
    --
    OPEN OUT_CURSOR FOR
     SELECT
        C .cupl_cta nro_cuenta,
        C .cupl_banc codigo_financiera,
        b.banc_descri nombre_banco,
        C .cupl_tcta tipo_deposito,
        C .cupl_terc id_beneficiario,
        decode(
            C .cupl_tipo,
            'C',
            'Cuenta',
            'E',
            'Encargo',
            'O'
        ) tipo,
        substr(C .CUPL_TERC_DESCRI, 1, 30) bene,
        C .CUPL_PLAN_TR trasla
    FROM
        VU_SFI.sf_tcupl C,
        VU_SFI.ge_tbanc b,
        VU_SFI.sf_tplan p
    WHERE
        plan_plan = p_contratoinicial_init
        AND cupl_estado = 'A'
        AND C .cupl_banc = b.banc_banc(+)
        AND CUPL_USUACREA NOT IN ('BD_PORTAL');
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConSaldosCuentas;
/


GRANT EXECUTE ON CN_PCONSALDOSCUENTAS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSALDOSCUENTAS TO RL_CN
/

GRANT EXECUTE ON CN_PCONSALDOSCUENTAS TO RL_INTRANET
/

