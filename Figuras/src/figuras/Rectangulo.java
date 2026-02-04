/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package figuras;

/**
 *
 * @author Lenovo
 */
public class Rectangulo extends Figuras {

    double base;
    double altura;

    public Rectangulo(double b, double a) {
        super("Rectangulo");
        base = b;
        altura = a;
    }

    public void setArea() {
        this.area = base * altura;
    }

    public void setPerimetro() {
        this.perimetro = (base * 2) + (altura * 2);
    }

    public void dibujar() {
       int  i=0;
       int  j=0;
        super.dibujar();
        System.out.println("Dibujo");
        while (i< altura) {
            while (j< base) {
                System.out.print("*");
               j++;
            }
             System.out.println();
            j=0;
            i++;
        }
    }

}
