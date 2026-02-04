/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class PuntoTresSenior {
    
    public static String[] generarPalabrasAleatorias(int cantidad) {
		String[] palabrasAleatorias = new String[cantidad];

		 String[] palabras = {"a","b","c","d","e","f","g","h", "i","j","k","l",
                     "m","n","o","p","q","r","s","t","u","v","w",
            "x","y","z","f","g","h","i","b","m","n","o","p","q","r","s","t" };
		

		for (int i = 0; i < cantidad; i++) {
			  palabrasAleatorias[i] =palabras[(int) (Math.floor(Math.random() * ((palabras.length - 1) - 0 + 1) + 0))];  
		}
		return palabrasAleatorias;
	}
    
   public static void imprimir(String[] palabrasGeneradas) {
       String res ="";
		for (int i = 0; i <palabrasGeneradas.length; i++) {
			
                        res = res + palabrasGeneradas[i];
		}
                
       
                       System.out.println("La palabra generada es : " +  res + "el tamaño de la palabra es " +     res.length());
	}
   
   public static void main(String[] args) {
       int cantidadPalabras = 0;
       Scanner lectura = new Scanner (System.in);
       System.out.println("Ingrese el tamaño de la palabra a generar: ");
      cantidadPalabras  = lectura.nextInt();
       
		imprimir(generarPalabrasAleatorias(cantidadPalabras));
	}
}
