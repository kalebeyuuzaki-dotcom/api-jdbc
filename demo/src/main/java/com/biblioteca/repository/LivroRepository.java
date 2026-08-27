package com.biblioteca.repository;

import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;

import com.biblioteca.config.DatabaseConnection;
import com.biblioteca.model.Livro;

public class LivroRepository {

    // 1.Cadastra novo livro
    public void criar(Livro livro) {
        String sql = "INSERT INTO livro (titulo, genero, ano, data_criacao) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.conn();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getGenero());
            stmt.setInt(3, livro.getAno());
            stmt.setObject(4, livro.getDataCriacao());

            stmt.executeUpdate();
            
            // Pega a chave (id) gerada, e insere no id do molde.
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    livro.setId(rs.getLong(1));
                }
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                throw new RuntimeException("Não foi possível cadastrar: Já existe um livro com esse título e ano. ");
            }
            throw new RuntimeException("Erro ao salvar livro. ", e);
        }
    }
}
