package com.biblioteca.config;

import io.github.cdimascio.dotenv.Dotenv; // buscar as variáveis de ambiente
import java.sql.Connection; // Instancia um objeto para fazer conexões ao banco
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static Connection conn() {
        Dotenv dotenv = Dotenv.load();

        String url = dotenv.get("DB_URL");
        String user = dotenv.get("DB_USER");
        String password = dotenv.get("DB_PASSWORD");

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            throw new IllegalArgumentException("Erro ao conectar ao banco de dados. ", e);
        }
    }
}
