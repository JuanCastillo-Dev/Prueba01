package juan.castillo.prueba.model;

import java.sql.Connection;
import java.sql.SQLException;

public class ConexionBD {
    public static Connection obtenerConexion() throws SQLException {
        return SesionConexion.obtenerConexion();
    }
}

