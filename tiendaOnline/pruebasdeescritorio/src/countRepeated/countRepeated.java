/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package countRepeated;

import java.util.Arrays;
import java.util.Scanner;

//Guiovanny Anatoli Caro Daza
public class countRepeated {

    public static boolean arrOrdenar(int[] arreglo) {
        for (int i = 0; i < arreglo.length - 1; i++) {
            if (arreglo[i] > arreglo[i + 1]) {
                return false; // Encontró un elemento fuera de orden
            }
        }
        return true; // El arreglo está ordenado
    }

    public static int conteoDeOccurrencias(int[] arreglo, int numero) {
        int count = 0;

        if (!arrOrdenar(arreglo)) {
            System.out.println("The array is unordered. Sort...");
            Arrays.sort(arreglo); // Ordenar el arreglo
        }

        System.out.println("Ordered array: " + Arrays.toString(arreglo));
        
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == numero) {
                count++;
            } // Since the array is sorted, we can break early if the current number is greater than target
            else if (arreglo[i] > numero) {
                break;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number to be searched in the array : ");
        int numero = scanner.nextInt();

        System.out.print("Enter the size of the array: ");
        int tamaño = scanner.nextInt();

        int[] arreglo = new int[tamaño];

        for (int i = 0; i < tamaño; i++) {
            System.out.print("Enter a number for the position " + i + ": ");
            arreglo[i] = scanner.nextInt(); // Leer cada valor del arreglo
        }

        System.out.println("the given number " + numero + " the number of times that it is repeated is : " + conteoDeOccurrencias(arreglo, numero)); // Expected output: 2
    }
}
