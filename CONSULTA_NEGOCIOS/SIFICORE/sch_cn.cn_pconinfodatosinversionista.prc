--
-- CN_PCONINFODATOSINVERSIONISTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TACME (Table)
--   SF_TOPIN (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConInfoDatosInversionista (
  p_fondo_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosInversionista
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosInversionista
    --
    
  OPEN OUT_CURSOR FOR

   SELECT
    acme_opin opcion,
    opin_descri des,
    acme_saldo saldo,
    to_char(acme_ultdis, 'dd/mm/yyyy') fecha
  FROM
    VU_SFI.sf_tacme,
    VU_SFI.sf_topin
  WHERE
    acme_fond = p_fondo_init
    AND acme_plan = p_cuenta_init
    AND acme_opin <> 1
    AND acme_opin = opin_opin
  ORDER BY
    acme_opin;
	
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConInfoDatosInversionista;
/


GRANT EXECUTE ON CN_PCONINFODATOSINVERSIONISTA TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONINFODATOSINVERSIONISTA TO RL_CN
/

GRANT EXECUTE ON CN_PCONINFODATOSINVERSIONISTA TO RL_INTRANET
/

