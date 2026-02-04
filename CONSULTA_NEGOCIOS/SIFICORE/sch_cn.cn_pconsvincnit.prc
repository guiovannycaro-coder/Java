--
-- CN_PCONSVINCNIT  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TFDEI (Synonym)
--
CREATE OR REPLACE PROCEDURE   CN_PConsVincNit (
    p_nit_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el VincNit
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el VincNit
    --
    OPEN OUT_CURSOR FOR

 Select (fdei_fdei||'-'||fdei_nombre1||' '||fdei_nombre2||' '||fdei_apell1||' '||fdei_apell2) nomcliente 
 from sf_tfdei 
 where fdei_fdei=  p_nit_init;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsVincNit;
/


GRANT EXECUTE ON CN_PCONSVINCNIT TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSVINCNIT TO RL_CN
/

