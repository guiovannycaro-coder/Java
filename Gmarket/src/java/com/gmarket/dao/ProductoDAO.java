package com.gmarket.dao;


import com.gmarket.models.Producto;
import com.gmarket.util.executeQueryBD;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

public class ProductoDAO{

     executeQueryBD query = new executeQueryBD();
   
    ResultSet resulSelect;
    int r=0;
    public List buscar(String nombre) {
        List list=new ArrayList();
        String sql = "select * from producto where Nombres like '%"+nombre+"%'";
        try {
         
            resulSelect = query.executeSelectBd(sql);
            while (resulSelect.next()) {
                Producto p=new Producto();
                p.setId(resulSelect.getInt(1));
                p.setNombres(resulSelect.getString(2));
                p.setImagen(resulSelect.getString(3));
//                p.setFoto(rs.getBinaryStream(3));
                p.setDescripcion(resulSelect.getString(4));
                p.setPrecio(resulSelect.getDouble(5));
                p.setStock(resulSelect.getInt(6));                
                list.add(p);
            }
        } catch (Exception e) {
        }
        return list;
    }

    public Producto listarId(int id) {
        Producto p = new Producto();
        String sql = "select * from producto where IdProducto=" + id;
        try {
          
             resulSelect = query.executeSelectBd(sql);
            while (resulSelect.next()) {
                p.setId(resulSelect.getInt(1));
                p.setNombres(resulSelect.getString(2));
                p.setImagen(resulSelect.getString(3));
//                p.setFoto(rs.getBinaryStream(3));
                p.setDescripcion(resulSelect.getString(4));
                p.setPrecio(resulSelect.getDouble(5));
                p.setStock(resulSelect.getInt(6));                
            }
        } catch (Exception e) {
        }
        return p;
    }

    public List listar() {
        List lista = new ArrayList();
        String sql = "select * from producto";
        try {            
          
                resulSelect = query.executeSelectBd(sql);
            while (resulSelect.next()) {
                Producto p = new Producto();
                p.setId(resulSelect.getInt(1));
                p.setNombres(resulSelect.getString(2));
                p.setImagen(resulSelect.getString(3));
//                p.setFoto(rs.getBinaryStream(3));
                p.setDescripcion(resulSelect.getString(4));
                p.setPrecio(resulSelect.getDouble(5));
                p.setStock(resulSelect.getInt(6));                
                lista.add(p);
            }
        } catch (Exception e) {
        }
        return lista;
    }

    public void listarImg(int id, HttpServletResponse response) {
        String sql = "select * from producto where IdProducto=" + id;
        InputStream inputStream = null;
        OutputStream outputStream = null;
        BufferedInputStream bufferedInputStream = null;
        BufferedOutputStream bufferedOutputStream = null;
        response.setContentType("image/*");
        try {
            outputStream = response.getOutputStream();
          resulSelect = query.executeSelectBd(sql);
            if (resulSelect.next()) {
                inputStream = resulSelect.getBinaryStream("Foto");
            }
            bufferedInputStream = new BufferedInputStream(inputStream);
            bufferedOutputStream = new BufferedOutputStream(outputStream);
            int i = 0;
            while ((i = bufferedInputStream.read()) != -1) {
                bufferedOutputStream.write(i);
            }
        } catch (Exception e) {
        }
    }
    public int AgregarNuevoProducto(Producto p){
        String sql="insert into producto(Nombres,Foto,Descripcion,Precio,Stock)"
                + "values('"+p.getNombres()+"','"+p.getImagen()+"','"+p.getDescripcion()+"',"+p.getPrecio()+","+p.getStock()+")";
        try {
         
            
             boolean rpt = query.executeUpdateBd(sql);
             
        } catch (Exception e) {
        }
        return r;
    }
}
