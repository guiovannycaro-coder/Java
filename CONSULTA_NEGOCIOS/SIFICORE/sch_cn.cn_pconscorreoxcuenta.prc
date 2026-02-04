--
-- CN_PCONSCORREOXCUENTA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CORREOS_NEGOCIO (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConsCorreoXCuenta
(
p_cuenta_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el CorreoXCuenta
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el CorreoXCuenta
    --
OPEN OUT_CURSOR FOR 

select r.c_correo email 
from reporteo.correos_negocio@sire_fasagaia r 
where r.n_encargo= p_cuenta_init and r.n_codreporte(+) = 16 ;

			 
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsCorreoXCuenta;
/


GRANT EXECUTE ON CN_PCONSCORREOXCUENTA TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSCORREOXCUENTA TO RL_CN
/

