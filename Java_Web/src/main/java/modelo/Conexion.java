package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static Connection cnx = null;

    public static Connection obtener() throws SQLException, ClassNotFoundException {
        try {
            if (cnx == null || cnx.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                cnx = DriverManager.getConnection("jdbc:mysql://localhost:3306/bd_veterinaria?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC", "root", "2556229");
            }
        } catch (SQLException | ClassNotFoundException ex) {
            throw ex;
        }
        return cnx;
    }


    public static void cerrar() throws SQLException {
        if (cnx != null && !cnx.isClosed()) {
            cnx.close();
        }
    }
}
