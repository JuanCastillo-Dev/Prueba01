package juan.castillo.prueba.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SesionConexion {
    private static String host = "";
    private static String port = "3306";
    private static String database = "";
    private static String user = "";
    private static String password = "";

    public static void configurar(String hostRds, String portRds, String dbName, String userRds, String passRds) {
        host = hostRds == null ? "" : hostRds.trim();
        port = (portRds == null || portRds.trim().isEmpty()) ? "3306" : portRds.trim();
        database = dbName == null ? "" : dbName.trim();
        user = userRds == null ? "" : userRds.trim();
        password = passRds == null ? "" : passRds;
    }

    public static String construirUrlJdbc() {
        return "jdbc:mysql://" + host + ":" + port + "/" + database
                + "?useSSL=true&requireSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    }

    public static Connection obtenerConexion() throws SQLException {
        if (host.isEmpty() || database.isEmpty() || user.isEmpty()) {
            throw new SQLException("Ingresa Host, Base de Datos y Usuario de AWS RDS primero.");
        }
        return DriverManager.getConnection(construirUrlJdbc(), user, password);
    }

    public static boolean probarConexion() throws SQLException {
        try (Connection cn = obtenerConexion()) {
            return cn != null && !cn.isClosed();
        }
    }
}

