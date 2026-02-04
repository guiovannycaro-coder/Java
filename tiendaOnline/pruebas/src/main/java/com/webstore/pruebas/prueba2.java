/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.webstore.pruebas;

/**
 *
 * @author USER
 */
public class prueba2 {
    
public static void main(String[] args) {
        // Test the method with an example
        int[] sortedArray = {1, 2, 3, 3, 4, 5};
        int target = 3;
        System.out.println(countOccurrences(sortedArray, target)); // Expected output: 2
    }

    public static int countOccurrences(int[] array, int target) {
        int count = 0;
        
        // Traverse through the sorted array
        for (int num : array) {
            if (num == target) {
                count++;
            }
            // Since the array is sorted, we can break early if the current number is greater than target
            else if (num > target) {
                break;
            }
        }
        
        return count;
    }
}