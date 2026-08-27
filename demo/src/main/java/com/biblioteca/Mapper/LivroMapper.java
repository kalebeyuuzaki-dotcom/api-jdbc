package com.biblioteca.mapper;

import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.model.Livro;

public class LivroMapper {
    public static Livro toEntity(LivroRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Livro livro = new Livro();
        livro.setTitulo(dto.titulo());
        livro.setGenero(dto.genero());
        livro.setAno(dto.ano());
        livro.setDataCriacao(null);

        return livro;
    }
}