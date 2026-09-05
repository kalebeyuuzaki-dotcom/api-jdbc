package com.biblioteca.dto;

import java.sql.ResultSet;
import java.sql.SQLException;

public record LivroResponseDTO(
    long id,
    String titulo,
    String genero,
    Integer ano
) {
    public LivroResponseDTO(ResultSet rs) throws SQLException {
        this(
            rs.getLong("id"),
            rs.getString("titulo"),
            rs.getString("genero"),
            rs.getInt("ano")
        );
    }
}
