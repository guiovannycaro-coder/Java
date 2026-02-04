--
-- CN_PPERMISOGEREPD  (Procedure) 
--
--  Dependencies: 
--   DUAL (Synonym)
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TFOND (Synonym)
--   SF_TPTPL (Synonym)
--   SF_TPLAN (Synonym)
--   SF_TFDEI (Synonym)
--   SF_TGERE (Synonym)
--
CREATE OR REPLACE PROCEDURE   CN_PPermisoGerePD (
    p_permiso_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR

select plan_fond, plan_gere_pd
        from sf_tplan,
             sf_tptpl,
             sf_tfdei,
             sf_tgere,
             sf_tfond
        where ptpl_fond = plan_fond
          and ptpl_plan = plan_plan
          and ptpl_tipo = 'T'
          and ptpl_clas = 'P'
          and ptpl_status = 'A'
          and (plan_estact <> 'CAN' or (plan_estact = 'CAN' and plan_feccan >= to_date(
                substr(to_char(fond_fech_dist, 'yyyymmdd'), 1, 6) || '01', 'yyyymmdd')))
          and ptpl_fdei = fdei_fdei
          and fond_fond = plan_fond
          and plan_fond not in (842, 550, 201)
          and plan_fond not in (842, 550, 750, 701, 480, 450, 650, 850, 201)
          and gere_gere = plan_gere_pd
          and plan_gere_pd in (SELECT REGEXP_SUBSTR(p_permiso_init, '[^,]+', 1, LEVEL)
                               FROM DUAL
                               CONNECT BY REGEXP_SUBSTR(p_permiso_init, '[^,]+', 1, LEVEL) IS NOT NULL)
          and rownum = 1
        order by plan_fond;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PPermisoGerePD;
/


GRANT EXECUTE ON CN_PPERMISOGEREPD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PPERMISOGEREPD TO RL_CN
/

