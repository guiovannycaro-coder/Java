
package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Datos2 {

    private Connection cnn;

    public Datos2() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            String db = "jdbc:mysql://localhost/carrito";
            cnn = DriverManager.getConnection(db, "root", "");
        } catch (Exception ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public boolean validarUsuario(String usuario, String clave) {
        try {
            String sql = "select (1) from usuarios usuarios where idusuario = '" + usuario + "'"
                    + " and clave='" + clave + "'";

            Statement st = cnn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {

                return true;
            } else {

                return false;
            }

        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }

    public int getPerfil(String usuario) {
        try {
            String sql = "select idPerfil from usuarios usuarios where idusuario = '" + usuario + "'";

            Statement st = cnn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {

                return rs.getInt("idPerfil");
            } else {
                return -1;

            }

        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return -1;

        }
    }

    public boolean existeusuario(String usuario) {

        try {
            String sql = "select (1) from usuarios usuarios where idusuario = '" + usuario + "'";

            Statement st = cnn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {

                return true;
            } else {
                return false;

            }
        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    }

    public String agregarUsuario(Usuario miUsuario) {

        try {
            String sql = "insert into usuarios  values('"
                    + miUsuario.getiDUsuario() + "','"
                    + miUsuario.getNombre() + "','"
                    + miUsuario.getApellidos() + "', '"
                    + miUsuario.getContrasena() + "',"
                    + miUsuario.getPerfil() + ")";

            Statement st = cnn.createStatement();
            st.executeUpdate(sql);
            return "Usuario Agregado oorrectamente";

        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return "Usuario No Agregado";
        }

    }

    public String modificarUsuario(Usuario miUsuario) {

        try {
            String sql = "update usuarios  set "
                    + "nombres =  '" + miUsuario.getNombre() + "', "
                    + "apellidos  = '" + miUsuario.getApellidos() + "', "
                    + " clave      = '" + miUsuario.getContrasena() + "', "
                    + "idPerfil  = " + miUsuario.getPerfil() + " "
                    + "where idusuario = " + miUsuario.getiDUsuario() + "'";

            Statement st = cnn.createStatement();
            st.executeUpdate(sql);
            return "Usuario Modificado oorrectamente";

        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return "Usuario No Modificado";
        }
    }

    public String borrarUsuario(String usuario) {

        try {
            String sql = "delete from  usuarios where idusuario = " + usuario + "'";

            Statement st = cnn.createStatement();
            st.executeUpdate(sql);

            return "Usuario eliminado oorrectamente";
        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return "Usuario No Eliminado";
        }

    }

    public ResultSet getUsuarios() {

        try {
            String sql = "select * from usuarios";
            Statement st = cnn.createStatement();
            return st.executeQuery(sql);
        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
    }

    public int numerousuarios() {
        try {
            String sql = "select count(*) as num from usuarios";
            Statement st = cnn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt("num");
            } else {
                return 0;
            }

        } catch (SQLException ex) {
            Logger.getLogger(Datos2.class.getName()).log(Level.SEVERE, null, ex);
            return 0;
        }

    }

}
