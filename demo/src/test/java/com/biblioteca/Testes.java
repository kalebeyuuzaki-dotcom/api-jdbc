package com.biblioteca;

import com.biblioteca.repository.LivroRepositoryMySQL;
import com.biblioteca.service.impl.LivroService;
import com.biblioteca.dto.LivroRequestDTO;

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
