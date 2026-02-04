--
-- CN_PMOVIMIENTOTIPO  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   MOV_INVERSIONIS (Synonym)
--   TIPO_MOVIMIENTO (Synonym)
--
CREATE OR REPLACE PROCEDURE        CN_PMovimientoTipo (
    p_contrato_init IN VARCHAR2,
    p_fechaini_init IN VARCHAR2,
	p_fechafin_init IN VARCHAR2,
	p_tipomov_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

 select substr(subcuenta,11,12) subcu, to_char(fecmovim, 'DDMMYYYY') fecha, 
 to_char(vlrmovim/100, '999,999,999,999.99') valor, sbenefic, conmovim,tipo_movimiento.clase_movimiento AS clasemovimiento
 from mov_inversionis
 JOIN TIPO_MOVIMIENTO ON mov_inversionis.tipmovin = TIPO_MOVIMIENTO.tipo_movimiento
 where contrato = p_contrato_init and  
 clase_movimiento like nvl(upper ('%' || p_tipomov_init || '%' ),clase_movimiento)
 and fecmovim BETWEEN to_date(p_fechaini_init,'DDMMYYYY')    and 
 to_date(p_fechafin_init,'DDMMYYYY')      order by fecmovim;
EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PMovimientoTipo;
/


