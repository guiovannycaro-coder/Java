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
public class Cuadrado  extends Figuras{
    private double lado;

    public Cuadrado(double l) {
       super("Cuadrado");
       lado=l;
    }
    
    public void setArea(){
    this.area=lado*lado;
    }
    
       public void setPerimetro(){
    this.perimetro=lado*4;
    }
       
       public void dibujar(){
       super.dibujar();
           System.out.println("Dibujo");
           for(int i=1;i<=lado;i++){
               for(int j=1;j<=lado;j++){
                    System.out.print("*");
               }
                 System.out.print("\n");
           }
       }
}
