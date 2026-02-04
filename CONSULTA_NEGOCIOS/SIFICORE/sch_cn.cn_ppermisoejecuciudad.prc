--
-- CN_PPERMISOEJECUCIUDAD  (Procedure) 
--
--  Dependencies: 
--   DUAL (Synonym)
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QPLAN (Package)
--   ALIANZA_SALDO_FECHA (Function)
--   SALD_PROM_SEM_AL (Function)
--   SALD_PROM_TRI_AL (Function)
--   SF_TFOND (Synonym)
--   SF_TPTPL (Synonym)
--   SF_TPLAN (Synonym)
--   SF_TFDEI (Synonym)
--   SF_TGERE (Synonym)
--
CREATE OR REPLACE PROCEDURE                   CN_PPermisoEjecuCiudad(
    p_permiso_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR)
AS
BEGIN
    OPEN OUT_CURSOR FOR

       select plan_fond,
               fond_descri,
               plan_gere_pd,
               gere_descri,
               sum(NVL(vu_sfi.alianza_saldo_fecha(plan_fond, plan_plan, fond_fech_dist), 0) / 1000)       actual,
               sum(NVL(vu_sfi.alianza_saldo_fecha(plan_fond, plan_plan, fond_fech_dist - 1), 0) / 1000)   antes,
               sum((NVL(vu_sfi.alianza_saldo_fecha(plan_fond, plan_plan, fond_fech_dist), 0) / 1000 -
                    NVL(vu_sfi.alianza_saldo_fecha(plan_fond, plan_plan, fond_fech_dist - 1), 0) / 1000)) varsaldo,
               sum(NVL(vu_sfi.sf_qplan.sald_prom_plan(plan_fond, plan_plan, fond_fech_dist, 'MC'), 0) /
                   1000)                                                                                  spromedio_mc,
               sum(NVL(vu_sfi.sf_qplan.sald_prom_plan(plan_fond, plan_plan, fond_fech_dist, 'MA'), 0) /
                   1000)                                                                                  spromedio_ma,
               sum((NVL(vu_sfi.sf_qplan.sald_prom_plan(plan_fond, plan_plan, fond_fech_dist, 'MC'), 0) / 1000 -
                    NVL(vu_sfi.sf_qplan.sald_prom_plan(plan_fond, plan_plan, fond_fech_dist, 'MA'), 0) /
                    1000))                                                                                varpromedio,
               SUM(NVL(VU_SFI.SALD_PROM_tri_al(plan_fond, plan_plan, fond_fech_dist), 0) / 1000)          spromedio_tri,
               SUM(NVL(VU_SFI.SALD_PROM_SEM_al(plan_fond, plan_plan, fond_fech_dist), 0) / 1000)          spromedio_sem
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
          and (plan_estact not in ('CAN', 'ANU') or (plan_estact = 'CAN'
            and plan_feccan >= to_date('01' || to_char(add_months(fond_fech_dist, -1), 'MMRRRR'), 'DDMMRRRR')))
          and ptpl_fdei = fdei_fdei
          and fond_fond = plan_fond
          and plan_fond not in (842, 550, 201)
          and plan_fond not in (842, 550, 750, 701, 480, 450, 650, 850, 201)
          and gere_gere = plan_gere_pd
          and plan_gere_pd in (SELECT REGEXP_SUBSTR(p_permiso_init, '[^,]+', 1, LEVEL)
                               FROM DUAL
                               CONNECT BY REGEXP_SUBSTR(p_permiso_init, '[^,]+', 1, LEVEL) IS NOT NULL)
group by plan_gere_pd, gere_descri, plan_fond,fond_descri
order by plan_fond, plan_gere_pd;

EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('ERROR');
        DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
        RAISE;
END CN_PPermisoEjecuCiudad;
/


GRANT EXECUTE ON CN_PPERMISOEJECUCIUDAD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PPERMISOEJECUCIUDAD TO RL_CN
/

