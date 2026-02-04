--
-- CN_PCONSUBCUENTAOPERCAJAUNO  (Procedure) 
--
--  Dependencies: 
--   DUAL (Table)
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConSubCuentaOperCajaUno
(p_nombre_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SubCuentaOperCajaUno
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SubCuentaOperCajaUno
    --
OPEN OUT_CURSOR FOR 
              select to_char(sysdate,'dd/mm/yyyy - hh:mi:ss am') fecha, 'p_nombre_init' usuario,  '' tel, ' ' tretiro,  ' ' fretiro 
				from SYS.dual  ;
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConSubCuentaOperCajaUno;
/


GRANT EXECUTE ON CN_PCONSUBCUENTAOPERCAJAUNO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSUBCUENTAOPERCAJAUNO TO RL_CN
/

GRANT EXECUTE ON CN_PCONSUBCUENTAOPERCAJAUNO TO RL_INTRANET
/

