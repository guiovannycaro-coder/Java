--
-- CN_PCONCLIENTEENCARGO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TFIAU (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConClienteEncargo (
  p_cedula_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el ClienteEncargo
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el ClienteEncargo
    --
  OPEN OUT_CURSOR FOR
SELECT
    p.fiau_tite tipo,
    p.fiau_desc nombre,
    p.fiau_iden rela,
    p.fiau_clas clase
  FROM
    VU_SFI.sf_tfiau p
  WHERE
    p.fiau_iden = p_cedula_init;
EXCEPTION
  WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConClienteEncargo;
/


GRANT EXECUTE ON CN_PCONCLIENTEENCARGO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONCLIENTEENCARGO TO RL_CN
/

GRANT EXECUTE ON CN_PCONCLIENTEENCARGO TO RL_INTRANET
/

