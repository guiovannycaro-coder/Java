--
-- CN_PCONSVINFECHAS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   VINCULACIONES (Table)
--   FD_TPYIM ()
--   FD_TPYIM (Synonym)
--   FD_TPYIM (Table)
--   FD_TRPFI (Synonym)
--   FD_TRPFI ()
--   FD_TRPFI (Table)
--
CREATE OR REPLACE PROCEDURE                 CN_PConsVinFechas (
    p_fechaInicio_init IN VARCHAR2,
	 p_fechaFin_init IN VARCHAR2,
    OUT_CURSOR OUT SYS_REFCURSOR
) AS BEGIN
    OPEN OUT_CURSOR FOR

   Select VINC_VINC,VINC_PYIM,VINC_PLAN,VINC_NIT,VINC_FCREA,VINC_FRECIBE,VINC_FDEVOL,VINC_FRECDEV,VINC_FACEPTADO,VINC_SOLICITUD,
VINC_DEVOL,VINC_SIGED,VINC_VIIM,VINC_USUCREA,VINC_USURECIBE ,VINC_USUDEVOL,VINC_USURECDEV,VINC_USUACEPTA,
pyim_pyim, pyim_descri, rpfi_fide, RPFI_USUA , vinc_observ
from scripta.vinculaciones,fd_trpfi@sifi, fd_tpyim@sifi
where vinc_pyim=pyim_pyim and rpfi_tipo ='DG' and (rpfi_fide = pyim_fide_inmob or rpfi_fide = pyim_fide)
and
 vinc_fcrea >= to_char(to_date(p_fechaInicio_init ,'DDMMYY'),'ddmmyy')
and vinc_fcrea <=  to_char(to_date(p_fechaFin_init ,'DDMMYY'),'ddmmyy');


EXCEPTION
    WHEN OTHERS THEN DBMS_OUTPUT.PUT_LINE('ERROR');
DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
END CN_PConsVinFechas;
/


