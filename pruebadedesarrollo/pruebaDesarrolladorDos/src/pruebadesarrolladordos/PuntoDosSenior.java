/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class PuntoDosSenior {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numero1 = digiteUnNumero();
        int numero2 = digiteUnNumero();
        char operation = getOperation();
        int resultado = calc(numero1, numero2, operation);
        System.out.println("El resultado de la operación: " + resultado);
    }

    public static int digiteUnNumero() {
        System.out.println("Introduzca un número:");
        int num;
        if (scanner.hasNextInt()) {
            num = scanner.nextInt();
        } else {
            System.out.println("Te has equivocado al introducir el número. Inténtalo de nuevo.");
            scanner.next();
            num = digiteUnNumero();
        }
        return num;
    }

    public static char getOperation() {

        System.out.println("Menu de Seleccion de Operaciones");
        System.out.println("Digite el simbolo + para realisar la suma");
        System.out.println("Digite el simbolo - para realisar la resta");
        System.out.println("Digite el simbolo * para realisar la multiplicacion");
        System.out.println("Digite el simbolo / para realisar la division");
        System.out.println("Digite el simbolo # para sacar  la raiz cuadrada ");
        System.out.println("Digite el simbolo de la operacion a realizar:");

        char operation;
        if (scanner.hasNext()) {
            operation = scanner.next().charAt(0);
        } else {
            System.out.println("Ha cometido un error al entrar en la operación. Inténtalo de nuevo.");
            scanner.next();
            operation = getOperation();
        }
        return operation;
    }

    public static double raizCuadrada(int numero) {
        double temporal;

        double sr = numero / 2;

        do {
            temporal = sr;
            sr = (temporal + (numero / temporal)) / 2;
        } while ((temporal - sr) != 0);

        return sr;
    }

    public static int calc(int num1, int num2, char operation) {
        int resultado = 0, suma;
        switch (operation) {
            case '+':
                resultado = num1 + num2;
                break;
            case '-':
                resultado = num1 - num2;
                break;
            case '*':
                resultado = num1 * num2;
                break;
            case '/':
                resultado = num1 / num2;
                break;
            case '#':
                suma = num1 + num2;
                System.out.println("La raiz cuadrada del primer numero " + raizCuadrada(num1));
                System.out.println("La raiz cuadrada del segundo numero" + raizCuadrada(num2));
                resultado = (int) raizCuadrada(suma);
                break;
            default:
                System.out.println("La operación no se reconoce. Repite la entrada.");
                resultado = calc(num1, num2, getOperation());
        }
        return resultado;
    }
}
