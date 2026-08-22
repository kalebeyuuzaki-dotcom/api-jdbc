package main.java.com.biblioteca.repository;

import com.biblioteca.config.DatabaseConnection;
import com.biblioteca.model.Livro;

import java.sql.*;

public class LivroRepository {
    // CREATE (Salva novo livro)
    public Livro salvar(Livro livro) {
        String sql = "INSERT INTO livro (nome, genero, ano) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, livro.getNome());
            stmt.setString(2, livro.getGenero());
            stmt.setInt(3, livro.getAno());

            stmt.executeUpdate();

            try (ResultSet generatorKeys = stmt.getGeneratedKeys()) {
                if (generatorKeys.next()) {
                    livro.setId(generatorKeys.getId(1));
                }
            }

            return Livro;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar livro: " + e.getMessage(), e);
        }
    }

}
