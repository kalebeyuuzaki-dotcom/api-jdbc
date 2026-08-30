package com.biblioteca.repository.impl;

import java.util.List;
import java.util.ArrayList;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.SQLException;
import com.biblioteca.repository.LivroRepository;
import com.biblioteca.config.DatabaseConnection;
import com.biblioteca.dto.*;
import com.biblioteca.model.Livro;

public class LivroRepositoryMySQL implements LivroRepository {

    // 1.Cadastra novo livro
    @Override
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

    // 2.Buscar livro por título
    @Override
    public List<LivroResponseDTO> buscarLivroPorTitulo(Livro livro) {
        // O controller deve receber o DTO do livro
        // O service só valida se o DTO está vazio (if (dto = null))
        // O repository retorna o DTO completo se encontrou no banco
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

}
