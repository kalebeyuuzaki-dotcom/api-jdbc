package com.biblioteca.config;

import io.github.cdimascio.dotenv.Dotenv; // buscar as variáveis de ambiente
import java.sql.Connection; // Instancia um objeto para fazer conexões ao banco
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static final Dotenv dotenv = Dotenv.load();
    public static final String url = dotenv.get("DB_URL");
    public static final String user = dotenv.get("DB_USER");
    public static final String password = dotenv.get("DB_PASSWORD");

    public static Connection conn() {    
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados. ", e);
        }
    }
}
