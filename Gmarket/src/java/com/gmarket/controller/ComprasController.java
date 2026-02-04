/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.gmarket.controller;


import com.gmarket.dao.ClienteDAO;
import com.gmarket.dao.ComprasDAO;
import com.gmarket.dao.ProductoDAO;
import com.gmarket.models.Cliente;
import com.gmarket.models.Pago;
import com.gmarket.models.Producto;
import javax.servlet.http.HttpServlet;

public class ComprasController extends HttpServlet{
      Pago pago = new Pago();
    Cliente cl = new Cliente();
    ClienteDAO cldao = new ClienteDAO();
    ComprasDAO cdao = new ComprasDAO();
    ProductoDAO pdao = new ProductoDAO();
    Producto p = new Producto();
    int item = 0;
    int cantidad = 1;
    double subtotal = 0.0;
    double totalPagar = 0.0;
}
