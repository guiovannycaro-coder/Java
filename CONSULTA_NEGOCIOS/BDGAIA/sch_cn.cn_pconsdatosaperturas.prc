--
-- CN_PCONSDATOSAPERTURAS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   INVERSIONISTAS (Synonym)
--
CREATE OR REPLACE PROCEDURE CN_PConsDatosAperturas (
    p_ciudad_init IN VARCHAR2,
	 p_fechainicial_init IN VARCHAR2,
	 	 p_fechafinal_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR
	

select movingre, movimdia, contrato,nomxxinv,flaxciud,to_char(salmespr/100,'999,999,999,999.99') valorsal,flacance,to_char(feultpro, 'DDMMYYYY') fechac,ejecutivo, 
to_char(feinginv, 'DDMMYYYY') fechai from INVERSIONISTAS where flaxciud = p_ciudad_init and feinginv >=  to_date( p_fechainicial_init , 'DDMMYYYY') and 
feinginv <= to_date(p_fechafinal_init, 'DDMMYYYY') order by feinginv;																										

EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PConsDatosAperturas;
/


