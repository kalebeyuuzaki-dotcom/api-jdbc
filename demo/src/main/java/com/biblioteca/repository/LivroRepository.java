package com.biblioteca.repository;

import java.util.List;
import com.biblioteca.model.Livro;
import com.biblioteca.dto.LivroResponseDTO;

public interface LivroRepository {
    void criar(Livro livro);
    List<LivroResponseDTO> buscarLivroPorTitulo(Livro livro);
}
