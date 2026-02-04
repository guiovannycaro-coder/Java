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
public class Prueba4 {
public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        int numero,y,x;
  
 
            System.out.println("Escribe un numero X ");
            x = sc.nextInt();
 
            if (!(x>= 0)) {
                System.out.println("Debes escribir un numero mayor que 0");
            }
            
                 System.out.println("Escribe un numero Y ");
            y = sc.nextInt();
 
            if (!(y >= 0)) {
                System.out.println("Debes escribir un numero mayor que 0");
            }
 
       numero = x + y;    
 
        int suma = 0;
 
        for (int i = 1; i <= numero / 2; i++) {
 
            if (numero % i == 0) {
                suma += i;
            }
 
        }
 
        if (numero == suma) {
            
            if(suma <= x){
                  System.out.println("Es un numero perfecto mayor " + numero);
            }
           if(suma >= y){
                        System.out.println("Es un numero perfecto menor " + numero);
           }
        } else {
            System.out.println("No es un numero perfecto");
        }
 
    }
}
