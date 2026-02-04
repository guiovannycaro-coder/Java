/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.facturacion.config;

/**
 *
 * @author Lenovo
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    Connection con;

    public Conexion() {

        try {

     
               Class.forName("com.mysql.jdbc.Driver");
              String db = "jdbc:mysql://localhost:3306/pruebabd";
              con = DriverManager.getConnection(db, "root", "");
          

            

        } catch (Exception ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public Connection getConnection() {
        return con;
    }
}
