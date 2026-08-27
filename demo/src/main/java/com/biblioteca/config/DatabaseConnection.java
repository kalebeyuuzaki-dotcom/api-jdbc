package com.biblioteca.config;

import io.github.cdimascio.dotenv.Dotenv; // buscar as variáveis de ambiente
import java.sql.Connection; // Instancia um objeto para fazer conexões ao banco
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final Dotenv dotenv = Dotenv.load();
    private static final String url = dotenv.get("DB_URL");
    private static final String user = dotenv.get("DB_USER");
    private static final String password = dotenv.get("DB_PASSWORD");

    // Construtor privado.
    private DatabaseConnection() {}

    public static Connection conn() {    
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados. ", e);
        }
    }
}
