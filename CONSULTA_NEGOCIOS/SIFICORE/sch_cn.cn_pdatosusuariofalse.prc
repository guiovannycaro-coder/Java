--
-- CN_PDATOSUSUARIOFALSE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TGERE (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PDatosUsuarioFalse (
    p_usuario_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el DatosUsuarioFalse
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el DatosUsuarioFalse
    --
    OPEN OUT_CURSOR FOR
	

select gere_gere ejecutivo, gere_descri nombreje from sf_tgere where gere_clase ='P' 	
and gere_usuario like nvl(upper ('%' || p_usuario_init || '%' ),gere_email)
order by gere_descri;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PDatosUsuarioFalse;
/


GRANT EXECUTE ON CN_PDATOSUSUARIOFALSE TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PDATOSUSUARIOFALSE TO RL_CN
/

