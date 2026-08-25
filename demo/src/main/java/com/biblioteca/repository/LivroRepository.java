package com.biblioteca.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.biblioteca.config.DatabaseConnection;
import com.biblioteca.model.Livro;

public class LivroRepository {

    // 1.Cadastra novo livro
    public void criar(Livro livro) {
        String sql = "INSERT INTO livro (titulo, genero, ano) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.conn();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getGenero());
            stmt.setInt(3, livro.getAno());

            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar usuário", e);
        }
    }
}
