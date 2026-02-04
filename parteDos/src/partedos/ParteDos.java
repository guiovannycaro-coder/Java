/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package partedos;

import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author Lenovo
 */
public class ParteDos {

    /**
     * @param args the command line arguments
     */
    public void calculadora(){
    
   
     double resultado = 0, num1 = 0, num2 = 0, operacion = 0;
      int opc=0;
       Scanner entrada = new Scanner(System.in);
       System.out.println("Menu para seleccionar las diferentes operaciones : \n");
      
       System.out.println("seleccione la opcion 1 para suma: \t");
        System.out.println("seleccione la opcion 2 resta: \t");
        System.out.println("seleccione la opcion 3 multiplicacion: \t");
        System.out.println("seleccione la opcion 4 division: \t");
        System.out.println("seleccione la opcion 5 raiz cuadrada: \t");
        
        System.out.println("Por favor digite una opcion del menu : \n");
        
        opc = entrada.nextInt();
        
         switch (opc) {
          case 1:
                System.out.println("digite el numero uno");
                num1 = entrada.nextDouble();
                 System.out.println("digite el numero dos");
                num2 = entrada.nextDouble();
                
                resultado = num1 + num2;
                System.out.println("el resultado de la suma es " +  resultado);
                break;
               case 2:
                System.out.println("digite el numero uno");
                num1 = entrada.nextDouble();
                 System.out.println("digite el numero dos");
                num2 = entrada.nextDouble();
                
                resultado = num1 - num2;
                System.out.println("el resultado de la resta es " +  resultado);
                break;
               case 3:
                System.out.println("digite el numero uno");
                num1 = entrada.nextDouble();
                 System.out.println("digite el numero dos");
                num2 = entrada.nextDouble();
                
                resultado = num1 * num2;
                System.out.println("el resultado de la multiplicacion es " +  resultado);
                break;
          case 4:
                System.out.println("digite el numero uno");
                num1 = entrada.nextDouble();
                 System.out.println("digite el numero dos");
                num2 = entrada.nextDouble();
                
                resultado = num1 / num2;
                System.out.println("el resultado de la division es " +  resultado);
                break;
          case 5:
                System.out.println("digite un numero");
                num1 = entrada.nextDouble();
              
                
                resultado = Math.sqrt(num1) ;
                System.out.println("La raíz cuadrada de " + num1 + " es " + resultado);
                break;
         
         
         
         }

    }
    

    
   public static int[] eliminarduplicados(int[] arr){
   
   return Arrays.stream(arr).distinct().toArray();
   }
    
    
    
    
 
    
    public static String[] generaPalabras(int cantidad){
        String[] palabrasAleatorias = new String[cantidad];
        String[] palabras = {"a","b","c","d","e","f","g","h", "i","j","k","l",
                     "m","n","o","p","q","r","s","t","u","v","w",
            "x","y","z","f","g","h","i","b","m","n","o","p","q","r","s","t"};
    
        String cadena = "";
    
         for(int i= 0;i<cantidad;i++){
           palabrasAleatorias[i] = palabras[(int) (Math.floor(Math.random() * ((palabras.length -1)-0+1)+0))];
         }
         
       
      return palabrasAleatorias;
    }
    
     public static void imprimir(String[] palabrasGeneradas){
     String res = "";
          for(int i= 0;i<palabrasGeneradas.length;i++){
           res = res + palabrasGeneradas[i];
         }
          
            System.out.println("la palabra generada es " + res );
     }

    public static void main(String[] args) {
        // TODO code application logic here
        ParteDos p = new ParteDos();
        p.calculadora();
        
        int cantidaddepalabras = 0;
        Scanner lec = new Scanner(System.in);
            System.out.println("digite la cantidad ");
        cantidaddepalabras = lec.nextInt();
        imprimir(p.generaPalabras(cantidaddepalabras));
    }
    
}
