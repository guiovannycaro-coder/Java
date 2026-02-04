--
-- CN_PRENTABILIDADNETA  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QSUPERBAN (Package)
--   ALIANZA_CANT_AFILIADOS_FONDO (Function)
--   ALIANZA_TRAE_VALOR_FONDO (Function)
--   ALIANZA_RENTABILIDAD (Function)
--   SF_TFOND (Synonym)
--   SF_QSUPERBAN (Synonym)
--   SF_TOPIN (Synonym)
--   SF_TINCI (Synonym)
--
CREATE OR REPLACE PROCEDURE           CN_PRentabilidadNeta
(
p_fechainicial_init IN VARCHAR2,
p_fechafinal_init IN VARCHAR2,
OUT_CURSOR OUT SYS_REFCURSOR)
AS
BEGIN
OPEN OUT_CURSOR FOR

select to_char(i.inci_feccie,'DDMMYYYY') fecha,
i.inci_fond fondo,
f.fond_descri nombre,
i.inci_OpIn   OpIn,
opin_Descri   Nombre_OpIn,
i.inci_uninet vunidad,
case when i.inci_fond = 300 then
vu_sfi.alianza_trae_valor_fondo(i.inci_fond, i.inci_feccie)
else
i.inci_vlrcie
end vfondo,
sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_030', i.inci_OpIn) r30,
SUBSTR(i.inci_rnedia, 1, 10) r1,
to_char(NVL((((POWER(1+(i.inci_rnedia/100),(1/365))-1)*365)*100),0),'9,999,999.99') rnominal,
to_char(sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_007', i.inci_OpIn)) r7,
case when i.inci_fond = 550 then
nvl(vu_sfi.alianza_rentabilidad(inci_fond, inci_feccie, to_number(substr(to_char(inci_feccie-4,'DDMMYYYY'),7,2)), i.inci_OpIn, 'N'), 0)
else
nvl(vu_sfi.alianza_rentabilidad(inci_fond, inci_feccie, to_number(substr(to_char(inci_feccie,'DDMMYYYY'),7,2)), i.inci_OpIn, 'N'), 0)
end rmc,
sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_180', i.inci_OpIn) r180,
sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_365', i.inci_OpIn) r365,
i.inci_rneper rac,
vu_sfi.alianza_cant_afiliados_fondo(i.inci_fond,to_date(p_fechainicial_init, 'DDMMYYYY')) adherentes
from sf_tinci i, sf_tfond f, sf_topin
where

i.inci_feccie BETWEEN p_fechainicial_init AND p_fechafinal_init AND
i.inci_fond   =  f.fond_fond
 and  f.fond_fond <> 651
 and  f.fond_fond <> 668
and  f.fond_fond <> 669
and i.inci_fond in (580)
and i.inci_opin   in ( 1, 600, 601, 602,603,604,605,606,607,608,609,610,611,612,616,613,627,620,623,619,621,624,626,628,614,615,617,625,618,622,629,630,631,633,634,635,636,637,638,639,640,641,642)
and opIn_OpIn     =  i.inci_OpIn
order by i.inci_fond asc;
EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PRentabilidadNeta;
/


GRANT EXECUTE ON CN_PRENTABILIDADNETA TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PRENTABILIDADNETA TO RL_CN
/

