--
-- CN_PSALDOSINVERSIONES  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   ESTADO_FONDO (Synonym)
--   PORTAF_INDEPENDIENTES (Synonym)
--
CREATE OR REPLACE PROCEDURE               CN_PSaldosInversiones (
    p_multif_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

	select to_char(pi.fecha_compra,'YYYY/MM/DD') fechac, pi.codigo_papel, pi.codigo_titulo, 
	to_char(pi.valor_presente, '999,999,999,999.99') valorp, to_char(pi.valor_nominal, '999,999,999,999.99') valorn, 
	to_char(pi.valor_compra,'999,999,999,999.99') valorc, to_char(pi.fecha_proceso, 'YYYY/MM/DD') fechap 
	from portaf_independientes pi, estado_fondo e 
	where contrato like '%' || p_multif_init || '%' and pi.fecha_proceso=e.feultval  and pi.codigo_fondo = e.codfondo  order by pi.codigo_papel;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PSaldosInversiones;
/


