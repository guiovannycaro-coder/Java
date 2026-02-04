--
-- CN_PVALIDARRECURSOPATH  (Procedure) 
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
CREATE OR REPLACE PROCEDURE CN_PValidarRecursoPath (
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para ValidarRecursoPath
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de ValidarRecursoPath
    DECLARE
        /* 0: error, 1: valido */
        p_valido NUMBER := 0;
BEGIN
    /* valida que el path corresponda con alguno de los recursos asociados al usuario */
    SELECT
        1 INTO p_valido
    FROM
        cn_tusuarios u
        JOIN cn_tusu_rol ur ON ur.usr_usu = u.usu_id
        JOIN cn_trol_rec rr ON rr.ror_rol = ur.usr_rol
        JOIN cn_trecursos re ON rr.ror_rec = re.rec_id
    WHERE
        u.usu_usuario = p_usuario_init
        AND REGEXP_LIKE(
            p_path_init,
            '(/){0,1}' || re.rec_url || '$',
            'c'
        );
/* salida final */
p_valido_out := p_valido;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
    /* salida final */
    p_valido_out := p_valido;
WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END;
END CN_PValidarRecursoPath;
/


GRANT EXECUTE ON CN_PVALIDARRECURSOPATH TO RL_CN
/

GRANT EXECUTE ON CN_PVALIDARRECURSOPATH TO RL_CONSULTAS_NEGOCIOS
/

