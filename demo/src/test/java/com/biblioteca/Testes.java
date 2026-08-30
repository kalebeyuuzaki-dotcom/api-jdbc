package com.biblioteca;

import com.biblioteca.service.LivroService;
import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.repository.impl.LivroRepositoryMySQL;

public class Testes {
    public static void main(String[] args) {

        // Cria o Repositorio
        LivroRepositoryMySQL repo = new LivroRepositoryMySQL();
        
        // Cria o DTO
        LivroRequestDTO dto = new LivroRequestDTO("Java: Facinho", "Didáticoo", 1444);

        // Valida no Service
        LivroService ser = new LivroService(repo);
        ser.salvar(dto);
    }

}
