
package clases;

import formularios.frmlogin;

public class JavaEscritorio {

    public static void main(String[] args) {
      
        Datos misdatos = new Datos();
                Datos2 misdatos2 = new Datos2();
                
       frmlogin  miLogin = new frmlogin();
          miLogin.setDatos(misdatos);
           miLogin.setDatos2(misdatos2);
       miLogin.setLocationRelativeTo(null);
       miLogin.setVisible(true);
    }
    
}
