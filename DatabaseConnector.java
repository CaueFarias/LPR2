//Caue Farias Martins CB3022595 CBTLPR2 - Trabalho Prático 04

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe para simular a conexão com o banco de dados SQL Server.
 *
 * NOTA: Esta classe é um esqueleto. A conexão real com o SQL Server
 * requer o driver JDBC específico (ex: sqljdbc4.jar) e um banco de dados
 * SQL Server em execução, o que não é possível no ambiente sandbox.
 * O código abaixo é um placeholder para a estrutura de conexão.
 */
public class DatabaseConnector {

    private static final String DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=aulajava";
    private static final String USER = "seu_usuario";
    private static final String PASS = "sua_senha";

    public static Connection getConnection() throws SQLException {
        // O driver para SQL Server precisa ser carregado.
        // Em projetos modernos, isso é feito automaticamente, mas pode ser necessário
        // adicionar Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        // dependendo da versão do JDBC.

        // Retorna uma conexão nula ou lança exceção, pois não há SQL Server real
        // no ambiente sandbox.
        throw new SQLException("Conexão com SQL Server não pode ser estabelecida no ambiente sandbox.");
        // return DriverManager.getConnection(DB_URL, USER, PASS);
    }
}

