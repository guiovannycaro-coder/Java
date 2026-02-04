/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

import java.util.Arrays;

/**
 *
 * @author Lenovo
 */
public class PuntoUnoSenior {
        int max = 8;
        int min = 1;
        int promedio = 0; 
        int suma=0;
        
         public static int[] eliminarDuplicados(int[] arr) {
        return Arrays.stream(arr).distinct().toArray();
    }
         
        public void valoresMaxMinProm(int array[]){
        
         int[] sinDuplicados = eliminarDuplicados(array);
         
          for (int i=0 ; i < sinDuplicados.length; i++){
             System.out.println( " La posicion del arreglo es  " + i + " elcontenido de la posicion es  " +sinDuplicados[i]  + "\n");
          }
            
        for (int i=0 ; i < sinDuplicados.length; i++){
            suma = suma + sinDuplicados [i];
        if(sinDuplicados[i] < min) {
            min = sinDuplicados [i];
        min = max =sinDuplicados[0];
        } else if(sinDuplicados [i]>max) {
            max = sinDuplicados [i];
        }
        promedio = suma / sinDuplicados.length;
        System.out.println( " el promedio es " +promedio+ " el maximo es " +max+ " el minimo es " +min );
        }
        }
        
        public static void main(String[] args) {
         int[] elementos = {15,12,54,8,6,78,16,23,15,1,5,5,8,4,6,2,56};
         
         PuntoDos p = new PuntoDos();
         p.valoresMaxMinProm(elementos);
    }
}
