/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 *
 * @author Lenovo
 */
public class PuntoDos {
    

        int max = 8;
        int min = 1;
        int promedio = 0; 
        int suma=0;
         
        public void valoresMaxMinProm(int array[]){

        for (int i=0 ; i < array.length; i++){
            suma = suma + array [i];
        if(array[i] < min) {
            min = array [i];
        min = max =array[0];
        } else if(array [i]>max) {
            max = array [i];
        }
        promedio = suma / array.length;
        System.out.println( " el promedio es " +promedio+ " el maximo es " +max+ " el minimo es " +min );
        }
        }
        
        public static void main(String[] args) {
         int[] elementos = {15,12,54,8,6,78,16,23,15,1,5,5,8,4,6,2,56};
         
         PuntoDos p = new PuntoDos();
         p.valoresMaxMinProm(elementos);
    }
        
}
