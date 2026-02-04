--
-- CN_PCONSFECHAMOVIMIENTO  (Procedure) 
--
--  Dependencies: 
--   DUAL (Synonym)
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--
CREATE OR REPLACE PROCEDURE  CN_PConsFechaMovimiento
(
p_fechaconsulta_init IN VARCHAR2,
OUT_CURSOR OUT SYS_REFCURSOR)                                                
AS
BEGIN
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el FechaMovimiento
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el FechaMovimiento
    --
OPEN OUT_CURSOR FOR 


select to_char(to_date(p_fechaconsulta_init, 'ddmmyyyy')+1, 'ddmmyyyy') x from dual;
			 
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsFechaMovimiento;
/


GRANT EXECUTE ON CN_PCONSFECHAMOVIMIENTO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSFECHAMOVIMIENTO TO RL_CN
/

