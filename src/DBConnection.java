//Caue Farias CB3022595

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Coloquei uma conexao local
    private static final String DB_URL =
        "jdbc:sqlserver://DESKTOP-QNKF9NPtegratedSecurity=true;encrypt=true;trustServerCertificate=true";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}
