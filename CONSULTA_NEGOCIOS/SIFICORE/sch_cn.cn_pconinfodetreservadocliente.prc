--
-- CN_PCONINFODETRESERVADOCLIENTE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   FD_TOPER (Table)
--   CP_TINPG (Table)
--   GE_TAUXIL (Table)
--   CP_TORPA (Table)
--   SF_TCTOP (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConInfoDetReservadoCliente (
    p_fondo_init IN VARCHAR2,
    p_clase_init IN VARCHAR2,
    p_cuenta_init IN VARCHAR2,
    p_nombre_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el InfoDetReservadoCliente
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el InfoDetReservadoCliente
    --
    
    OPEN OUT_CURSOR FOR
    SELECT
        to_char(inpg_feccre, 'dd/mm/yyyy hh:mi:ss') fecha,
        INPG_ORPA orden,
        INPG_FPAG fpago,
        t.AUXI_NIT id,
        substr(t.auxi_descri, 1, 40) nombre,
        INPG_REC_RESERV valor,
        inpg_usua usuario,
        INPG_SPTE concepto,
        DECODE(
            oper_esta,
            'G',
            'Grabada',
            'I',
            'Insertada',
            'A',
            'Autorizada',
            'RK',
            'Recaudada',
            'X',
            'Anulada(Rechazada)',
            'L',
            'Liquidada',
            'C',
            'Causada',
            'PP',
            'Pagada Parcialmente',
            'PG',
            'Pagada'
        ) estado
    FROM
         VU_SFI.CP_TINPG,
         VU_SFI.cp_torpa,
         VU_SFI.fd_toper,
         VU_SFI.ge_tauxil t
    WHERE
        INPG_SF_FOND = p_fondo_init
        AND INPG_SF_PLAN = p_cuenta_init
        AND INPG_REC_RESERV > 0
        AND INPG_AUXI_BENEFI = t.auxi_auxi(+)
        AND inpg_orpa = orpa_orpa
        AND inpg_vigorpa = orpa_vigorpa
        AND inpg_cias = orpa_cias
        AND orpa_fd_oper = oper_oper
        AND orpa_cias = oper_fide
    UNION
    SELECT
        to_char(CTOP_FECHA, 'dd/mm/yyyy hh:mi:ss') fecha,
        CTOP_CTOP orden,
        CTOP_OPERACION fpago,
        t.AUXI_NIT id,
        substr(t.auxi_descri, 1, 40) nombre,
        CTOP_VALOR valor,
        CTOP_USUA usuario,
        CTOP_OBSERVA concepto,
        CTOP_PROCESADOSN estado
    FROM
         VU_SFI.SF_TCTOP,
         VU_SFI.ge_tauxil t
    WHERE
        CTOP_FOND = p_fondo_init
        AND CTOP_PLAN = p_cuenta_init
        AND CTOP_FDEI = t.auxi_auxi(+)
        AND CTOP_PROCESADOSN = 'N'
        AND CTOP_ANULADOSN = 'N'
        AND CTOP_FUENTE = 'APL_FUTURA';
EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConInfoDetReservadoCliente;
/


GRANT EXECUTE ON CN_PCONINFODETRESERVADOCLIENTE TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONINFODETRESERVADOCLIENTE TO RL_CN
/

GRANT EXECUTE ON CN_PCONINFODETRESERVADOCLIENTE TO RL_INTRANET
/

