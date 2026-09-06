package com.biblioteca.repository.impl;

import java.util.List;

import java.util.ArrayList;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import com.biblioteca.config.DatabaseConnection;
import com.biblioteca.dto.*;
import com.biblioteca.model.Livro;

public class LivroRepositoryMySQL {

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

    public List<LivroResponseDTO> buscarLivroPorTitulo(Livro livro) {
        String termoBusca = (livro != null && livro.getTitulo() != null) ? livro.getTitulo().trim() : "";

        if (termoBusca.isEmpty()) {
            return new ArrayList<>();
        }

        String sql = "SELECT id, titulo, genero, ano FROM livro WHERE titulo LIKE ?";

        // Cria a lista que vai guardar cada resultado do ResultSet
        List<LivroResponseDTO> livrosResponseDto = new ArrayList<>();

        try (Connection conn = DatabaseConnection.conn();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, '%' + termoBusca + '%');

            // Guarda o resultado da busca em um ResultSet
            try (ResultSet rs = stmt.executeQuery()) {

                // Adiciona a lista cada consulta do ResultSet
                while (rs.next()) {
                    livrosResponseDto.add(new LivroResponseDTO(rs));
                }
            }

            return livrosResponseDto;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao consultar livro. ");
        }
    }

    // 3. Atualiza um livro via método PATCH
    public LivroResponseDTO atualizar(Livro livro) {
        StringBuilder sql = new StringBuilder("UPDATE livro SET ");
        List<Object> parametros = new ArrayList<>();
        String sqlSelect = "SELECT id, titulo, genero, ano FROM livro WHERE id = ?";

        if (livro.getTitulo() != null) {
            sql.append("titulo = ?, ");
            parametros.add(livro.getTitulo());
        }

        if (livro.getGenero() != null) {
            sql.append("genero = ?, ");
            parametros.add(livro.getGenero());
        }

        if (livro.getAno() != null) {
            sql.append("ano = ?, ");
            parametros.add(livro.getAno());
        }

        sql.setLength(sql.length() - 2);
        sql.append(" WHERE id = ?");
        parametros.add(livro.getId());

        try (Connection conn = DatabaseConnection.conn();
                PreparedStatement updateStmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < parametros.size(); i++) {
                updateStmt.setObject(i + 1, parametros.get(i));
            }

            int linhaAfetada = updateStmt.executeUpdate();

            if (linhaAfetada > 0) {

                try (PreparedStatement selectStmt = conn.prepareStatement(sqlSelect)) {
                    selectStmt.setLong(1, livro.getId());

                    try (ResultSet rs = selectStmt.executeQuery()) {
                        if (rs.next()) {
                            return new LivroResponseDTO(rs);
                        }
                    }
                }
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar livro no banco de dados. ", e);
        }
    }

    public boolean existePorId(Long id) {
        String sql = "SELECT 1 FROM livro WHERE id = ?";
        try (Connection conn = DatabaseConnection.conn();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next(); // Retorna true se achar o ID, false se não achar
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao verificar existência do livro.", e);
        }
    }

}
