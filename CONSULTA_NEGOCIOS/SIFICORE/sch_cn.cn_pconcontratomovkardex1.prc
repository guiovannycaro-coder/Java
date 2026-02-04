--
-- CN_PCONCONTRATOMOVKARDEX1  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_VSAAP (View)
--   SF_TMOVI (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConContratoMovKardex1 (
  p_cuenta_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ContratoMovKardex1
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ContratoMovKardex1
    --
  OPEN OUT_CURSOR FOR
  
   SELECT
    saap_plan Encargo,
    saap_nromov_apor Aporte,
    to_char(saap_fecha_apor, 'yyyy/mm/dd') Fecha_Aporte,
    saap_dias_faltantes_pena Dias_Penaliza,
    (
      SELECT
        MAX(movi_fech_vto_apor)
      FROM
        VU_SFI.sf_tmovi
      WHERE
        movi_Fond = saap_Fond
        AND movi_nromov = saap_nromov_apor
    ) Fecha_Vence,
    saap_opin OpIn,
    saap_opin_descri Opcion_de_Inversion,
    saap_Titular Id_Titular,
    saap_nombre_titular Nombre_del_Titular,
    saap_pifo Plan_Inv,
    saap_suCt Subcuenta,
    saap_valor Valor_Aporte,
    saap_saldo Saldo_Aporte,
    saap_saldo_canje Saldo_Canje,
    saap_rete_contg_sin_liberar Cngte_SIN_Liberar,
    saap_posible_retefu Retefuente,
    saap_posible_penali Penalizacion,
    saap_saldo_disponible Saldo_Disponible,
    saap_costos_oper Vr_Costos_Oper,
    saap_rendi_brutos Rends_Brutos,
    saap_comision Vr_Comision_Ejecutada,
    saap_Rendi_Netos Rends_Netos,
    saap_saldo_rendi Saldos_Rends,
    saap_rete_fuente Vr_Rete_Fuente,
    saap_rete_fuente_rendi Vr_RFte_Rends,
    saap_penalizacion Vr_Penalizacion,
    saap_rete_contg_aportes Vr_RetCongte_Aporte,
    saap_rete_contg_retiros Vr_RetCongte_Retiros,
    saap_rete_contg_saldo Saldo_Contingente,
    months_between(SYSDATE, saap_fecha_apor) meses
  FROM
    VU_SFI.sf_vsaap
  WHERE
    saap_plan = p_cuenta_init;
	
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConContratoMovKardex1;
/


GRANT EXECUTE ON CN_PCONCONTRATOMOVKARDEX1 TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCONTRATOMOVKARDEX1 TO RL_CN
/

GRANT EXECUTE ON CN_PCONCONTRATOMOVKARDEX1 TO RL_INTRANET
/

