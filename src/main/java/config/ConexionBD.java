package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:postgresql://1.pgsqlserver.com:5432/gamabasis_facturacion";
    private static final String USER = "gamabasis_facturacion";
    private static final String PASSWORD = "Progra22026*";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}