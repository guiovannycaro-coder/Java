--
-- CN_PSALDOSCANJE  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   CANJES (Synonym)
--
CREATE OR REPLACE PROCEDURE               CN_PSaldosCanje (
    p_contrato_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
   OPEN OUT_CURSOR FOR

  select codigon2, LTRIM (to_char(sum(valorche/100),'999,999,999,999,999.99')) canje from canjes c 
  where codigon2 = p_contrato_init  group by codigon2;

EXCEPTION
   WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
RAISE;
END CN_PSaldosCanje;
/


