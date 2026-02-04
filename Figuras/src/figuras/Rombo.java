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
public class Rombo extends Figuras {
     double diametro1;
    double diametro2;
 double lado;
    public Rombo(double d1, double d2,double l) {
        super("Rombo");
         diametro1 = d1;
        diametro2 = d2;
         lado= l;
    }
    
     public void setArea() {
        this.area = diametro1 * diametro2/2;
    }

    public void setPerimetro() {
        this.perimetro = lado*4;
    }
    
        public void dibujar() {
        super.dibujar();
        System.out.println("Dibujo");
          int diametro = (int)diametro1;
        for (int i = 0; i <= diametro1; i++) {
            for (int j = diametro-i; j >0; j--) {
                System.out.print(" ");
       
            }
            
              for (int k = 0; k <i; k++) {
                System.out.print(" *");
            }
              System.out.println();
              
        }
           for (int i = 0; i <= diametro1; i++) {
               for (int j =0; j <=i; j++) {
                  System.out.print(" ");
               }
              
                    for (int j= diametro-i-1; j >0; j--) {
                System.out.print(" *");
            }
                           System.out.println();
           }
        
        
    }
}
