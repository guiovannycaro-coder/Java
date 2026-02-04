/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebas;

import static pruebas.NewClass.FindInt;

/**
 *
 * @author Lenovo
 */
public class pruebaNew {
   public static String[] responseM( Integer input ) {
		
	 //Insert your code here 
	 String[] response = new String[input];
		for (int i=1; i<=input; i++){
			if (i%3 == 0 || i%5 == 0)
				response[i-1] = "FizzBuzz";
			else if (i%3 == 0)
				response[i-1] = "Fizz";
			else if (i%5 == 0)
				response[i-1] = "Buzz";
			else
				response[i-1] = String.valueOf(i);
		}
		return response;
}
   
   public static void main(String args[]) {

Integer i = 5;
System.out.print(responseM(i));
   }
}

