--
-- CN_PCONPROYECTORANGOS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TCBLOQ (Table)
--   SF_TTPPA (Table)
--   SF_TOFIC (Table)
--   SF_TPLAN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConProyectoRangos (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ProyectoRangos
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ProyectoRangos
    --
    OPEN OUT_CURSOR FOR
   SELECT
        plan_pifo,
        plan_descri NOMBRE_CUENTA,
        plan_estact codigo_estadio,
        PLAN_GEN_COS_OPER comision_operacion,
        plan_fond codigo_clase,
        plan_fond CODIGO_fondo,
        plan_plan codigo_cuenta,
        ofic_descri oficina,
        plan_digito digito,
CASE
            WHEN plan_estact = 'BLO' THEN plan_estact || '-' || cbloq_descripcion
            ELSE plan_estact
        END estadop,
        TPPA_DESCRI
    FROM
         VU_SFI.sf_tplan,
         VU_SFI.sf_tcbloq,
         VU_SFI.sf_tofic,
         VU_SFI.SF_TTPPA
    WHERE
        plan_ofic = ofic_ofic(+)
        AND plan_cbloq = cbloq_codigo(+)
        AND plan_plan >= p_contratoinicial_init
        AND plan_plan <= p_contratofinal_init
        AND TPPA_TPPA(+) = PLAN_TPPA;
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConProyectoRangos;
/


GRANT EXECUTE ON CN_PCONPROYECTORANGOS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONPROYECTORANGOS TO RL_CN
/

GRANT EXECUTE ON CN_PCONPROYECTORANGOS TO RL_INTRANET
/

