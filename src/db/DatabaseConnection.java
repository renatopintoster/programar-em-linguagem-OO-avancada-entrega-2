package db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {

    private static final String CONFIG_FILE = "db.properties";

    public static Connection getConnection() {
        Properties props = carregarPropriedades();
        String url = props.getProperty("db.url");
        String user = props.getProperty("db.user");
        String password = props.getProperty("db.password", "");

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new DbException("Erro ao conectar ao banco de dados: " + e.getMessage(), e);
        }
    }

    public static void testarConexao() {
        try (Connection conn = getConnection()) {
            if (conn == null || conn.isClosed()) {
                throw new DbException("Nao foi possivel abrir a conexao com o banco.");
            }
        } catch (SQLException e) {
            throw new DbException("Erro ao testar conexao com o banco: " + e.getMessage(), e);
        }
    }

    private static Properties carregarPropriedades() {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_FILE)) {
            props.load(fis);
            return props;
        } catch (IOException e) {
            throw new DbException(
                    "Arquivo '" + CONFIG_FILE + "' nao encontrado. Copie 'db.properties.example' para '"
                            + CONFIG_FILE + "' e configure suas credenciais.",
                    e);
        }
    }
}
