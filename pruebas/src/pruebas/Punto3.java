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
public class Punto3 {

    public int puntoTercero(int n){
        int bc=0, bv=0, bd=0, bc2=0, bm=0,c=0;
       int resto;
     
         
         if(n >= 50000){
         bc = bc + 1;
         c= c - 50000;
         }

        if(n >= 20000){
                  bv = bv + 1;
                 c= c - 20000;
         }
                 
         if(n >= 10000){
                 bd = bd + 1;
                 c= c - 10000;
         }
         
        if(n >= 5000){
                bc2 = bc2 + 1;
                 c= c - 5000;
         }
         if(n >= 1000){
             bm= bm + 1;
                 c= c - 1000;
         }
         
         resto = c;
         
         return resto;
    }
    public static void main(String[] args) {
        int numero=0;
         Scanner s = new Scanner(System.in);
         System.out.println("Por favor digite la nota :");
         numero = s.nextInt();
         Punto3  p3 = new Punto3();
         
         p3.puntoTercero(numero);
         
    }
}
