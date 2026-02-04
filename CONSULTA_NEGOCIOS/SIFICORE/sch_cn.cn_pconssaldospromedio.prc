--
-- CN_PCONSSALDOSPROMEDIO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_TGERE (Table)
--   SF_QPLAN (Package)
--   SF_TPLAN (Table)
--   SF_TCOPL (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConsSaldosPromedio
(
p_fechasys_init IN VARCHAR2,
p_ejecutivo_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el SaldosPromedio
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el SaldosPromedio
    --
OPEN OUT_CURSOR FOR 

SELECT c.plan_plan cuenta, c.plan_descri nombrec, 
 NVL(vu_sfi.sf_qplan.sald_prom_plan(c.plan_fond, c.plan_plan,to_date(p_fechasys_init,'ddmmyyyy'), 'MC'),0) spromedio, 
 NVL(SUM(d.COPL_VCOMISION),0) comis, e.gere_gere codigo, e.gere_descri nombre 
FROM vu_sfi.sf_tplan c, vu_sfi.sf_tcopl d, vu_sfi.sf_tgere e 
 where  c.plan_gere_pd = to_number(p_ejecutivo_init) and c.plan_fond=d.copl_fond(+) and c.plan_plan=d.copl_plan(+) and
 d.copl_feccie(+)>=to_date(substr(p_fechasys_init,1,6)||'01','ddmmyyyy') and 
 plan_fond not in (842,550,750,701,480,450,650,850) and 
d.copl_feccie(+)<to_date(p_fechasys_init,'ddmmyyyy')+1 and c.plan_gere_pd = e.gere_gere(+) 
group by c.plan_fond, 
c.plan_plan,c.plan_descri, e.gere_gere, e.gere_descri ,c.plan_gere_pd
order by c.plan_fond, c.plan_descri;

			 
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsSaldosPromedio;
/


GRANT EXECUTE ON CN_PCONSSALDOSPROMEDIO TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSSALDOSPROMEDIO TO RL_CN
/

