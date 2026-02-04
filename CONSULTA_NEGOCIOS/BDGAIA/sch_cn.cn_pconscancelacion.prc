--
-- CN_PCONSCANCELACION  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   DBMS_OUTPUT (Synonym)
--   PARTIC_INVERSION (Synonym)
--   MOV_INVERSIONIS (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PConsCancelacion (
    p_ciudad_init IN VARCHAR2,
	p_fechainicial_init IN VARCHAR2,
	p_fechafinal_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR

 select p.nrodocpe, m.contrato,to_char(m.fecmovim,'DDMMYYYY') fecha,m.tipmovin,
 to_char(m.vlrmovim/100,'999,999,999,999.99') valor,substr(m.conmovim,1,50) concepto,m.numcommo 
 from mov_inversionis m, partic_inversion p 
 where 
 m.fecmovim >= to_date(p_fechainicial_init,'DDMMYYYY') 
 and m.fecmovim <= to_date(p_fechafinal_init,'DDMMYYYY') 
 and m.tipmovin <> '38' and m.contrato = p.contrato and 
 m.contrato in (select contrato from inversionistas where flacance = 'SI' 
 and flaxciud like '%' || p_ciudad_init ||'%' and m.fecmovim = feultpro ) order by m.fecmovim,m.contrato;

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsCancelacion;
/


