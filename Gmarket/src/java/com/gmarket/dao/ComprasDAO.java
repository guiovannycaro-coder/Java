package com.gmarket.dao;


import com.gmarket.models.Compra;
import com.gmarket.models.DetalleCompra;
import com.gmarket.models.Producto;
import com.gmarket.util.executeQueryBD;


import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ComprasDAO {

     executeQueryBD query = new executeQueryBD();
   
   
       ResultSet resulSelect;

    public int IdCompra() {
        int idc = 0;
        String sql = "select max(idCompras) from compras";
        try {

            resulSelect = query.executeSelectBd(sql);
  
            while (resulSelect.next()) {
                idc = resulSelect.getInt(1);
            }
        } catch (Exception e) {
        }
        return idc;
    }

    public int guardarCompra(Compra co) {
        String sql = "insert into Compras(idCliente,idPago, FechaCompras,Monto,Estado)"
                + "values("+co.getIdCliente()+","+co.getIdPago()+","+co.getFecha()+","+co.getMonto()+","+co.getEstado()+")";
        try {
   
                  boolean rpt = query.executeUpdateBd(sql);
        } catch (Exception e) {
        }
        return 1;
    }

    public int guardarDetalleCompra(DetalleCompra dc) {
        String sql = "insert into Detalle_Compras(idProducto,idCompras, Cantidad, PrecioCompra)"
                + "values("+dc.getIdproducto()+","+dc.getIdcompra()+","+dc.getCantidad()+","+dc.getPrecioCompra()+")";
        try {
           
            boolean rpt = query.executeUpdateBd(sql);
       
        } catch (Exception e) {
        }
        return 1;
    }

    public List misCompras(int id) {
        List lista = new ArrayList();
        String sql = "select * from compras where idCliente=" + id;
        try {
       
            resulSelect = query.executeSelectBd(sql);
            while (resulSelect.next()) {
                Compra com = new Compra();
                com.setId(resulSelect.getInt(1));
                com.setIdCliente(resulSelect.getInt(2));
                com.setIdPago(resulSelect.getInt(3));
                com.setFecha(resulSelect.getString(4));
                com.setMonto(resulSelect.getDouble(5));
                com.setEstado(resulSelect.getString(6));
                lista.add(com);
            }
        } catch (Exception e) {
        }
        return lista;
    }

    public List Detalle(int id) {
        List lista = new ArrayList();
        String sql = "select DC.idDetalle, P.Foto, P.Nombres, DC.idCompras, DC.Cantidad, DC.PrecioCompra FROM detalle_compras DC inner join "
                + "producto P on P.idProducto = DC.idProducto where idCompras=" + id;
        try {
 
           resulSelect = query.executeSelectBd(sql);
            while (resulSelect.next()) {
                DetalleCompra dcom = new DetalleCompra();
                dcom.setId(resulSelect.getInt(1));
                dcom.setProducto(new Producto());
                dcom.getProducto().setImagen(resulSelect.getString(2));
                dcom.getProducto().setNombres(resulSelect.getString(3));
                dcom.setIdcompra(resulSelect.getInt(4));
                dcom.setCantidad(resulSelect.getInt(5));
                dcom.setPrecioCompra(resulSelect.getDouble(6));
                lista.add(dcom);
            }
        } catch (Exception e) {
        }
        return lista;
    }

    public int Pagar(double monto) {
        String sql = "insert into pago(Monto)values("+monto+")";
        try {
    
               boolean rpt = query.executeUpdateBd(sql);
        } catch (Exception e) {
        }
        return 1;
    }

    public int IdPago() {
        int idpago = 0;
        String sql = "select max(idPago) from pago";
        try {
    
           resulSelect = query.executeSelectBd(sql);
            while (resulSelect.next()) {
                idpago = resulSelect.getInt(1);
            }
        } catch (Exception e) {
        }
        return idpago;
    }
}
