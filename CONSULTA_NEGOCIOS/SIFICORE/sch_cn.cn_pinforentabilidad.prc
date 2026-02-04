--
-- CN_PINFORENTABILIDAD  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   SF_QSUPERBAN (Package)
--   ALIANZA_CANT_AFILIADOS_FONDO (Function)
--   ALIANZA_TRAE_VALOR_FONDO (Function)
--   SF_TFOND (Synonym)
--   SF_QSUPERBAN (Synonym)
--   SF_TOPIN (Synonym)
--   SF_TINCI (Synonym)
--
CREATE OR REPLACE PROCEDURE  CN_PInfoRentabilidad
(
p_fechainicial_init IN VARCHAR2,
p_fechafinal_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el InfoRentabilidad
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el InfoRentabilidad
    --
OPEN OUT_CURSOR FOR 

	select to_char(i.inci_feccie,'DDMMYYYY') fecha, 
			i.inci_fond fondo, 
			f.fond_descri nombre, 
			i.inci_OpIn OpIn,  
		opin_Descri Nombre_OpIn,  
		i.inci_uninet vunidad, 
		case 
			when i.inci_fond = 300 then 
			vu_sfi.alianza_trae_valor_fondo(i.inci_fond, i.inci_feccie) 
		else 
		i.inci_vlrcie 
			end vfondo, 
			sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_030', i.inci_OpIn) r30,  
			trunc(i.inci_rnedia, 6) r1, 
			0 rnominal, 
			to_char (sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_007', i.inci_OpIn)) r7,     
			0 rmc, 
			sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_180', i.inci_OpIn) r180,    
			sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_365', i.inci_OpIn) r365,    
		0 rac ,
	to_char(vu_sfi.alianza_cant_afiliados_fondo(i.inci_fond, to_date(p_fechafinal_init, 'DDMMYYYY')), '999,999') adherentes 
		from sf_tinci i, sf_tfond f, sf_topin         
		where

	i.inci_opin in (1, 600, 601, 602,603,604,605,606,607,608,609,610,611,612,616,613,627,620,623,619,621,624,626,628,614,615,617,625,618,622,629,630,631,633,634,635,636,637,638,639,640,641,642) 
		and i.inci_fond = f.fond_fond 
			and

	i.inci_fond in (580)
			and i.inci_feccie >= to_date(p_fechainicial_init, 'DDMMYYYY') 
			and i.inci_feccie <= to_date(p_fechafinal_init, 'DDMMYYYY') 
		and opin_OpIn     =  i.inci_OPIn            
		union all

	select to_char(i.inci_feccie,'DDMMYYYY') fecha, 
		i.inci_fond fondo, 
		f.fond_descri nombre, 
			i.inci_OpIn,             
			opin_Descri,             
		i.inci_uninet vunidad, 
	case 
		when i.inci_fond = 300 then 
vu_sfi.alianza_trae_valor_fondo(i.inci_fond, i.inci_feccie) 
else 
i.inci_vlrcie 
end vfondo, 
			sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_030', i.inci_OpIn) r30,   
		trunc(substr(i.inci_rnedia, 1, 14)) r1, 
		0 rnominal, 
		to_char(sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RBA_007', '1')) r7br,     
			0 rmc, 
		sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_180', i.inci_OpIn) r180,   
		sf_qsuperban.valor(i.inci_fond, i.inci_feccie, 'RNA_365', i.inci_OpIn) r365,    
			0 rac, 
		to_char(vu_sfi.alianza_cant_afiliados_fondo(i.inci_fond, to_date(p_fechafinal_init, 'DDMMYYYY')), '999,999') adherentes 
		from sf_tinci i, sf_tfond f, sf_topin     
	where i.inci_fond = 300
and i.inci_opin = '1' 
	and i.inci_fond = f.fond_fond 
		and i.inci_feccie >= to_date(p_fechainicial_init, 'DDMMYYYY') 
			and i.inci_feccie <= to_date(p_fechafinal_init, 'DDMMYYYY') 
		and opin_OpIn     =  i.inci_OPIn ;                     

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PInfoRentabilidad;
/


GRANT EXECUTE ON CN_PINFORENTABILIDAD TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PINFORENTABILIDAD TO RL_CN
/

