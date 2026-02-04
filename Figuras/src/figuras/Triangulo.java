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
public class Triangulo extends Figuras {
    
 
    double altura;
    double base;

    public Triangulo(double b, double h) {
        super("Triangulo");
          base = b;
        altura = h;
    }
    
     public void setArea() {
        this.area = base * altura/2;
    }

    public void setPerimetro() {
        this.perimetro = area+base+altura;
    }
    
        public void dibujar() {
        super.dibujar();
        System.out.println("Dibujo");
        for (int i = 0; i <= base; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("");
            
            }
            int alt = (int)altura;
            for (int j = alt-i; j > 0; j--) {
                System.out.print(" *");
               
            }
              System.out.println();
        }
    }
    
}
