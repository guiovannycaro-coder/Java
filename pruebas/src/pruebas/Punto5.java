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
public class Punto5 {
        
        
        public static void main(String[] args) {
            String oracion;
    
        Scanner s = new Scanner(System.in);
         System.out.println("Por favor digite la nota :");
       oracion = s.nextLine();
       
       String invertida = "";
		// Recorremos la original del final al inicio
		for (int indice = oracion.length() - 1; indice >= 0; indice--) {
			// Y vamos concatenando cada carácter a la nueva cadena
			invertida += oracion.charAt(indice);
		}
		System.out.println("Cadena original: " + oracion);
		System.out.println("Cadena invertida: " + invertida);
                
                StringBuilder stringBuilder = new StringBuilder(oracion);
		// Y llamar al método reverse de StringBuilder (lo convertimos a cadena con toString)
		String invertidas = stringBuilder.reverse().toString();
		System.out.println("Cadena original: " + oracion);
		System.out.println("Cadena invertida: " + invertidas);
    }
}
