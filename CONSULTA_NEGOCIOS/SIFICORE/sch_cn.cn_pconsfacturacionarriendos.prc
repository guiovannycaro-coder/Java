--
-- CN_PCONSFACTURACIONARRIENDOS  (Procedure) 
--
--  Dependencies: 
--   STANDARD (Package)
--   SYS_STUB_FOR_PURITY_ANALYSIS (Package)
--   DBMS_OUTPUT (Synonym)
--   FD_TCTAR (Table)
--   SF_QSIPLA (Package)
--   FA_TFACU (Table)
--   SF_QSIPLA (Synonym)
--   GE_TCIAS (Table)
--   GE_TAUXIL (Table)
--
CREATE OR REPLACE PROCEDURE  CN_PConsFacturacionArriendos
(p_cedula_init IN VARCHAR2,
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
  --   12000       RQ1678          23/08/2021   gml  . Se crea este procedimiento para consultar el FacturacionArriendos
  -- ---------- --------------- ------------ -------------- -----------------------------------------------------------------------------------------------------------------
  --
  -- ========== =============== ============ ============== ==================================================================================================================
  --
    --
    -- Responsable  de consultar  el FacturacionArriendos
    --
OPEN OUT_CURSOR FOR 

Select 
Facu_Fide Codigo_Negocio, 
cias_descri Descripcion_Negocio, 
Facu_Fdei Nit_tercero,
auxi_nombre1 || ' ' || auxi_nombre2 || ' ' || auxi_apell1 || ' ' || auxi_apell2  Descripcion_Tercero,
ctar_numero ID_Contrato, ctar_contrato  Numero_Contrato,  facu_nrodoc NroFactura, Facu_Estado  Estado_Factura, 
 Nvl(Facu_Vlr_Fijo,0) + Nvl( Facu_Vlr_Vble,0) + NVL(Facu_Vlr_Iva,0) Valor_TOTAL, 
to_char( facu_fec_corte, 'dd/mm/yyyy')  Fecha_Factura, to_char( facu_fecha_vcto, 'dd/mm/yyyy')  Fecha_Vencimiento, 
 facu_referencia2  referencia2, Sf_Qsipla.Respons_Fide( facu_fide, 'DG' )  director, 
Sf_Qsipla.Respons_Fide( facu_fide, 'FN' )  asistente 
from 
  VU_SFI.fa_tfacu, 
  VU_SFI.ge_tauxil, 
  VU_SFI.ge_tcias, 
  VU_SFI.fd_tctar 
where auxi_nit = facu_fdei and cias_cias = facu_fide and
ctar_numero = facu_ctar_numero and facu_estado in ('A','C') and 
facu_fdei = p_cedula_init order by facu_fide, facu_facu;

EXCEPTION
    WHEN OTHERS THEN
    DBMS_OUTPUT.PUT_LINE('ERROR');
    DBMS_OUTPUT.PUT_LINE('CODIGO : -1');
	RAISE;
END  CN_PConsFacturacionArriendos;
/


GRANT EXECUTE ON CN_PCONSFACTURACIONARRIENDOS TO AL_CONSULTAS_NEGOCIOS
/

GRANT EXECUTE ON CN_PCONSFACTURACIONARRIENDOS TO RL_CN
/

GRANT EXECUTE ON CN_PCONSFACTURACIONARRIENDOS TO RL_INTRANET
/

