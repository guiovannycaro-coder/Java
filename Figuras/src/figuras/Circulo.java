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
public class Circulo extends Figuras {
     double radio;
    

    public Circulo(double r) {
        super("Circulo");
          radio = r;
      
    }
    
     public void setArea() {
        this.area = 3.1416 * (radio *2);
    }

    public void setPerimetro() {
        this.perimetro =  (3.1416 *2) * radio;
    }
    
        public void dibujar() {
        super.dibujar();
        System.out.println("Dibujo");
          for(int i=1;i<=radio;i++){
               for(int j=1;j<=i;j++){
                    System.out.print("*");
               }
                 System.out.print("\n");
           }
    }
}
