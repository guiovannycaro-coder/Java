/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package figuras;

import java.util.Scanner;

/**
 *
 * @author Lenovo
 */
public class Principal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double wlado = 0, waltura = 0, wbase = 0, taltura = 0, tbase = 0, tradio = 0, diametro1 = 0, diametro2 = 0, lado = 0;
        int opc = 0;
        Scanner opcion = new Scanner(System.in);
        System.out.println("Menu para hallar aera y perimetro figuras: \n");

        System.out.println("seleccione la opcion 1 para cuadrado: \t");
        System.out.println("seleccione la opcion 2 pararectangulo: \t");
        System.out.println("seleccione la opcion 3 para  Triangulo: \t");
        System.out.println("seleccione la opcion 4 para Circulo: \t");
        System.out.println("seleccione la opcion 5 para Rombo: \t");
          System.out.println("Porfavor digite una opcion del menu : \n");
        opc = opcion.nextInt();

        switch (opc) {
            case 1:
                System.out.println("lado del cuadrado");
                wlado = entrada.nextDouble();
                Cuadrado objCuadrado = new Cuadrado(wlado);
                objCuadrado.setArea();
                objCuadrado.setPerimetro();
                objCuadrado.dibujar();
                break;
            case 2:
                System.out.println("base rectangulo");
                wbase = entrada.nextDouble();
                System.out.println("alturae rectangulo");
                waltura = entrada.nextDouble();
                Rectangulo objRectangulo = new Rectangulo(wbase, waltura);
                objRectangulo.setArea();
                objRectangulo.setPerimetro();
                objRectangulo.dibujar();
                break;
            case 3:
                System.out.println("base Triangulo");
                tbase = entrada.nextDouble();
                System.out.println("alturae Triangulo");
                taltura = entrada.nextDouble();
                Triangulo objTriangulo = new Triangulo(tbase, taltura);
                objTriangulo.setArea();
                objTriangulo.setPerimetro();
                objTriangulo.dibujar();

                break;
            case 4:
                System.out.println("Radio Circulo");
                tradio = entrada.nextDouble();
                Circulo objCirculo = new Circulo(tradio);
                objCirculo.setArea();
                objCirculo.setPerimetro();
                objCirculo.dibujar();
                break;
            case 5:
                System.out.println("Rombo diametro 1");
                diametro1 = entrada.nextDouble();
                System.out.println("Rombo diametro 2");
                diametro2 = entrada.nextDouble();
                System.out.println("Rombo lado");
                lado = entrada.nextDouble();

                Rombo objRombo = new Rombo(diametro1, diametro2, lado);
                objRombo.setArea();
                objRombo.setPerimetro();
                objRombo.dibujar();

                break;
        }
    }
}
