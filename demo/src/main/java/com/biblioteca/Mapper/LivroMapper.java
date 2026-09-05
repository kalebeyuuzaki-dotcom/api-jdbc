package com.biblioteca.mapper;

import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.dto.LivroRequestDtoToPatch;
import com.biblioteca.model.Livro;

public class LivroMapper {
    public static Livro toEntity(LivroRequestDTO dto) {
        if (dto == null) {
            return null;
        }

        Livro livro = new Livro();
        livro.setTitulo(dto.titulo().toUpperCase());
        livro.setGenero(dto.genero().toUpperCase());
        livro.setAno(dto.ano());
        livro.setDataCriacao();

        return livro;
    }

    public static Livro toEntityToPatch(LivroRequestDtoToPatch dto) {

        Livro livro = new Livro();
        livro.setId(dto.id());
        livro.setTitulo(dto.titulo().toUpperCase());
        livro.setGenero(dto.genero().toUpperCase());
        livro.setAno(dto.ano());

        return livro;
    }
}