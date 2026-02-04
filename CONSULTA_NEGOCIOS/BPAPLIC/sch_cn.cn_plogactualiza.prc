--
-- CN_PLOGACTUALIZA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TLAC_ACTUALIZACIONES (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PLogActualiza(
    p_usuario_init IN VARCHAR2,
    p_uri_init IN VARCHAR2,
	p_ip_init IN VARCHAR2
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para LogActualiza
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de LogActualiza
        INSERT INTO
            CN_TLAC_ACTUALIZACIONES (LAC_USUARIO, LAC_EQUIPO, LAC_OPCION)
        VALUES
            (p_usuario_init,p_uri_init, p_ip_init);
 EXCEPTION
    WHEN OTHERS THEN 
		DBMS_OUTPUT.PUT_LINE('ERROR');
		DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
		RAISE;
END CN_PLogActualiza;
/


