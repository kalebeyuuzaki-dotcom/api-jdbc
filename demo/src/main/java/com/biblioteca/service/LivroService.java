package com.biblioteca.service;

import com.biblioteca.repository.impl.LivroRepositoryMySQL;
import com.biblioteca.dto.*;
import com.biblioteca.mapper.LivroMapper;
import java.time.Year;
import java.util.List;

public class LivroService {
    private final LivroRepositoryMySQL repository;

    public LivroService(LivroRepositoryMySQL repository) {
        this.repository = repository;
    }

    // 1. Cria um novo livro
    public void salvar(LivroRequestDTO livro) {
        validarDTO(livro); // Valida os dados do DTO
        repository.criar(LivroMapper.toEntity(livro)); // Passa para o Repository Convertendo em Entidade

    }

    // 2. Buscar um livro pelo título ou parte dele
    public List<LivroResponseDTO> buscar(LivroRequestDTO dto) {
        validarDtoNulo(dto);
        List<LivroResponseDTO> result = repository.buscarLivroPorTitulo(LivroMapper.toEntity(dto));

        if (result.isEmpty()) {
            throw new RuntimeException("Livro não encontrado. ");
        }

        return result;
    }

    // 3. Atualiza campos do livro via método HTTP patch
    public LivroResponseDTO atualizar(LivroRequestDtoToPatch dto) {
        if (!repository.existePorId(dto.id())) {
        throw new RuntimeException("Não é possível atualizar: Livro com ID " + dto.id() + " não encontrado. ");
    }
        validarLivroDtoPatch(dto);
        LivroResponseDTO result = repository.atualizar(LivroMapper.toEntityToPatch(dto));
        return result;

    }

    // ======= Utilirários ======= //
    // Valida DTO vindo de um formulário
    private void validarDTO(LivroRequestDTO dto) {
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

    // Valida apenas se o DTO e título é nulo
    private void validarDtoNulo(LivroRequestDTO dto) {
        if (dto == null) {
            throw new RuntimeException("Informe o título do livro que deseja buscar. ");
        }
        if (dto.titulo() == null || dto.titulo().trim().isEmpty()) {
            throw new RuntimeException("Informe o título ou parte dele para fazer a busca. ");
        }
    }

    // Valida campos do DTO para método PATCH
    private void validarLivroDtoPatch(LivroRequestDtoToPatch dto) {
        if (dto.id() == null ) {
            throw new RuntimeException("O ID do livro é obrigatório. ");
        }

        if (dto.titulo() == null && dto.genero() == null && dto.ano() == null) {
            throw new RuntimeException("Informe ao menos um campo para atualização. ");
        }

        if (dto.titulo() != null && dto.titulo().trim().isEmpty()) {
            throw new RuntimeException("O novo título não pode ser vazio. ");
        }

        if (dto.genero() != null && dto.genero().trim().isEmpty()) {
            throw new RuntimeException("O novo título não pode ser vazio. ");
        }
    }
}
