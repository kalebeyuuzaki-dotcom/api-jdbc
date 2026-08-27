package com.biblioteca.service;

import java.time.Year;

import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.mapper.LivroMapper;
import com.biblioteca.repository.LivroRepository;

public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }    

    public void salvar(LivroRequestDTO livro) {
        validarDTO(livro); // Valida os dados do DTO
        repository.criar(LivroMapper.toEntity(livro)); // Passa para o Repository Convertendo em Entidade
        
    }

    public void validarDTO(LivroRequestDTO dto) {
        if (dto == null) {
            throw new RuntimeException("Informe os dados do livro. ");
        }
        if (dto.titulo() == null || dto.titulo().trim().isBlank()) {
            throw new RuntimeException("O título não pode ser vazio. ");
        }
        if (dto.genero() == null || dto.genero().trim().isBlank()) {
            throw new RuntimeException("O gênero não pode estar vazio. ");
        }
        int currentYear = Year.now().getValue();
        if (dto.ano() > currentYear || dto.ano() < 1455) {
            throw new RuntimeException("Ano de publicação inválido. ");
        }
    }

}
