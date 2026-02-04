/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pruebatecnica.ejecuta;

import com.pruebatecnica.datos.Datos;
import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author Lenovo
 */
public class Ejecucion {
    

    public void ordenarArreglo(int ta,Scanner o){
       
           
         int[] array = new int[ta];
         System.out.println("el tamaño del arreglo es : " + ta);
         

 
         for(int i=0; i<ta; i++)  
{     
array[i]=o.nextInt(); //reads elements from the user 
} 
   arrgloOrdenado(array);
   
   
     
  int iNumeroMayor = 0, iNumeroMenor=0, iPosicion=0,
  iPosicionMayor = 0,iPosicionMenor = 0;

   for (int x=1;x<array.length;x++){
  if (array[x]>iNumeroMayor){
    iNumeroMayor = array[x];
    iPosicionMayor = x;
  } else if (array[x]<iNumeroMenor) {
    iNumeroMenor = array[x];
    iPosicionMenor = x;
  }
  
}
   
System.out.println("El número mayor encontrado es " + iNumeroMayor);
System.out.println("Y se encuentra en la posición " + iPosicionMayor);
System.out.println("El número mayor encontrado es " + iNumeroMenor);
System.out.println("Y se encuentra en la posición " + iPosicionMenor);
   
   
    }
    

    
   
    public void arrgloOrdenado(int a[]){  
     Arrays.sort(a);
     System.out.println("El arreglo ordenado es " +  Arrays.toString(a));
    }






    public static void main(String[] args) {
        
         int tamano=0;
         Scanner obj = new Scanner(System.in);
         System.out.println("Por favor digitte el tamaño del arreglo");
         tamano = obj.nextInt();
         
        Ejecucion e = new Ejecucion();
         e.ordenarArreglo(tamano,obj);
        
      
    }
    
}
