package com.biblioteca.dto;

import java.sql.ResultSet;
import java.sql.SQLException;

public record LivroResponseDTO(
    String titulo,
    String genero,
    int ano
) {
    public LivroResponseDTO(ResultSet rs) throws SQLException {
        this(
            rs.getString("titulo"),
            rs.getString("genero"),
            rs.getInt("ano")
        );
    }
}
