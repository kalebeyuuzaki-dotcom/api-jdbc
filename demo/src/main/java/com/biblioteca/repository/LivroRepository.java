package com.biblioteca.repository;

import com.biblioteca.model.Livro;
import com.biblioteca.dto.LivroResponseDTO;
import java.util.List;

public interface LivroRepository {
    void criar(Livro livro);
    List<LivroResponseDTO> buscarLivroPorTitulo(Livro livro);
}
