/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebas;

import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class Punto2 {
    

         String chicocompleto = "(-_-)";
         String chicolaterald =  "_-)"; 
         String  chicoparciald = "-_-)"; 
         String chicofinald =   "-)";

         String chicolaterali =  "(_-"; 
         String  chicoparciali = "(-_-"; 
         String chicofinali =   "(-";
         
         String  ganster;
         
        public void chicosGanster(){
        
          int cantidad=0;
     
          Scanner s = new Scanner(System.in);
          System.out.println("digite la cantidad de chicos :");
          cantidad = s.nextInt();
          
          if(cantidad >=1 && cantidad<=255){
             System.out.println("la cantidad digitada es " +cantidad );
             if(cantidad == 1){
                 System.out.println(chicocompleto);
             }else{
                 if(cantidad % 2 == 0){
                    ganster =  chicofinali  + chicocompleto + chicolaterald ;
                      System.out.println("Gansters " +ganster);
                 }else{
                  ganster = chicoparciali + chicocompleto +  chicoparciald;
                           System.out.println("Gansters " +ganster);
                 }
             
             }
          }else {
          System.out.println("la cantidad digitada no es valida " +cantidad );
          }
       }
        
        public static void main(String[] args) {
        Punto2 p2 = new Punto2();
        p2.chicosGanster();
    }
}