--
-- CN_PVALIDARRECURSO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CN_TRECURSOS (Table)
--   CN_TROL_REC (Table)
--   CN_TUSU_ROL (Table)
--   CN_TUSUARIOS (Table)
--
CREATE OR REPLACE procedure   CN_PValidarRecurso (
    p_usuario_init IN VARCHAR2,
    p_path_init IN VARCHAR2,
    p_valido_out OUT NUMBER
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ValidarRecurso 
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ValidarRecurso 
DECLARE
    /* 0: error, 1: valido */
    p_valido NUMBER := 0;
BEGIN

   /* valida que el path corresponda con alguno de los recursos asociados al usuario */
    select 1 into p_valido_out
    from cn_tusuarios u
    join cn_tusu_rol ur on ur.usr_usu = u.usu_id
    join cn_trol_rec rr on rr.ror_rol = ur.usr_rol
    join cn_trecursos re on rr.ror_rec = re.rec_id
    where
        u.usu_usuario = p_usuario_init
        and REGEXP_LIKE(p_path_init, '(/){0,1}' || re.rec_url || '$', 'c');

    /* salida final */
    p_valido_out := p_valido;
EXCEPTION
    WHEN OTHERS THEN 
        DBMS_OUTPUT.PUT_LINE('ERROR');
        DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
        raise;
END;
END CN_PValidarRecurso;
/


