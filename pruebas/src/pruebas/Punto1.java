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
public class Punto1 {
    char  NuevaNota;
    int nota;
    public char CalcularNotas(int nota){
          System.out.println("La nota es  :" + nota);
    if(nota >= 19 && nota <= 20){
     NuevaNota ='A';
   }
    
   if(nota >= 16 && nota <= 18){
    NuevaNota ='B';
   }
   
    if(nota >= 13 && nota <= 15){
    NuevaNota ='C';
   }
            
      if(nota >= 10 && nota <= 12){
    NuevaNota ='D';
    }
   
          if(nota >= 1 && nota <= 9){
    NuevaNota ='E';
    }
          
          return  NuevaNota ;
  }   
    public static void main(String[] args) {
        int notas;
    
        Scanner s = new Scanner(System.in);
         System.out.println("Por favor digite la nota :");
        notas = s.nextInt();
        
        Punto1 pt = new Punto1();
        
        System.out.println("El valor de la nota es :");
        pt.CalcularNotas(notas);
                
    }
}
