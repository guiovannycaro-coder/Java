--
-- CN_PCONSALDOSGENERALD  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_VASPN (View)
--
CREATE OR REPLACE PROCEDURE CN_PConSaldosGeneralD (
    p_contratoinicial_init IN VARCHAR2,
    p_contratofinal_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SaldosGeneralD
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SaldosGeneralD
    --
    OPEN OUT_CURSOR FOR
             SELECT aspn_pifo, aspn_descri, aspn_estado, aspn_cost_oper,  aspn_fond, aspn_plan, aspn_ofic,
         aspn_digito, aspn_estadop,aspn_tppa_descri, aspn_fecha_saldo,aspn_inversiones, aspn_saldo, aspn_canje,
          aspn_ctrl_canc, aspn_reservado,aspn_disponi,aspn_gmf,aspn_sincon,aspn_retren,aspn_conting,aspn_pena,
          nvl(aspn_ingreso,'0') as aspn_ingreso,
          nvl(aspn_egreso,'0') as aspn_egreso,
          aspn_reserv_apor       
  FROM VU_SFI.sf_vaspn
    WHERE
        aspn_plan = p_contratoinicial_init;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConSaldosGeneralD;
/


GRANT EXECUTE ON CN_PCONSALDOSGENERALD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSALDOSGENERALD TO RL_CN
/

GRANT EXECUTE ON CN_PCONSALDOSGENERALD TO RL_INTRANET
/

