package com.biblioteca;

import com.biblioteca.service.LivroService;
import com.biblioteca.repository.LivroRepository;
import com.biblioteca.dto.LivroRequestDTO;

public class Testes {
    public static void main(String[] args) {

        // Cria o Repositorio
        LivroRepository repo = new LivroRepository();
        
        // Cria o DTO
        LivroRequestDTO dto = new LivroRequestDTO("Java: Facinho", "Didáticoo", 1444);

        // Valida no Service
        LivroService ser = new LivroService(repo);
        ser.salvar(dto);
    }

}
