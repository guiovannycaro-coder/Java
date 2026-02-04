--
-- CN_PCONDATOSFIRMASRELACIONADAS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TFIAU (Table)
--
CREATE OR REPLACE PROCEDURE CN_PConDatosFirmasRelacionadas
(
p_clase_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el FirmasRelacionadas
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el FirmasRelacionadas
    --
OPEN OUT_CURSOR FOR  

select p.fiau_tite tipo,p.fiau_desc nombre,p.fiau_iden rela,p.fiau_clas clase 
from VU_SFI.sf_tfiau p  
where p.fiau_fond=p_clase_init and p.fiau_plan = p_cuenta_init;

  EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END CN_PConDatosFirmasRelacionadas;
/


GRANT EXECUTE ON CN_PCONDATOSFIRMASRELACIONADAS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONDATOSFIRMASRELACIONADAS TO RL_CN
/

GRANT EXECUTE ON CN_PCONDATOSFIRMASRELACIONADAS TO RL_INTRANET
/

