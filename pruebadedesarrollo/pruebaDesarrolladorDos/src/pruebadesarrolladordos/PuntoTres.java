/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pruebadesarrolladordos;

import java.util.Stack;

/**
 *
 * @author Lenovo
 */
public class PuntoTres {

    public String volverinversa(String cadena) {

        if (cadena == null || cadena.equals("")) {
            return "La cadena no puede estar vacia";
        }

        Stack<Character> compara = new Stack<Character>();

        for (int i = 0; i < cadena.length(); i++) {
            compara.push(cadena.charAt(i));
        }

        StringBuilder stringbuilder = new StringBuilder();
        while (!compara.isEmpty()) {
            stringbuilder.append(compara.pop());
        }

        return stringbuilder.toString();
    }

    public static void main(String[] args) {
        String cadenaAInvertir = "Reverseme!";
        PuntoTres cadena = new PuntoTres();
        String cadenaInvertida = cadena.volverinversa(cadenaAInvertir);
        System.out.println("Mostrar cadena invertida: " + cadenaInvertida);
    }
}
