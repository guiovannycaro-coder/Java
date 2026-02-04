/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package countRepeated;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class formsUpload {
    
// Método para calcular el número de formas únicas de subir la escalera
    public static int calcularFormas(int steps) {
        
        int shape = 0;
        if (steps <= 0) return shape; // Si no hay escalones, no hay formas de subir
        if (steps == 1) return shape = 1; // Solo hay una forma de subir un escalón
        if (steps == 2) return shape = 2; // Dos formas de subir dos escalones: (1+1) o (2)

        // Arreglo para almacenar las formas de llegar a cada escalón
        int[] dp = new int[steps + 1];
        dp[1] = 1; // Una forma de subir un escalón
        dp[2] = 2; // Dos formas de subir dos escalones

        // Calcular las formas para cada escalón a partir del tercero
        for (int i = 3; i <= steps; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[steps]; // Total de formas de subir los escalones dados
    }

    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
           System.out.print("Enter the number of steps : ");
        int steps =  scanner.nextInt();
        int formasUnicas = calcularFormas(steps);
        System.out.println("The total number of unique ways to upload  " + steps + " steps is: " + formasUnicas);
    }
}