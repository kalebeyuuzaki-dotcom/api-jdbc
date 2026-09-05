package com.biblioteca;

import com.biblioteca.dto.LivroRequestDtoToPatch;
import com.biblioteca.repository.impl.LivroRepositoryMySQL;
import com.biblioteca.service.LivroService;
import com.google.gson.Gson;

public class Testes {
    public static void main(String[] args) {

        LivroRepositoryMySQL repo = new LivroRepositoryMySQL();
        LivroService serv = new LivroService(repo);
        
        
        String jsonManual = """
    {
        "id": 25,
        "titulo": "O Senhor dos Anéis",
        "genero": "Fantasi",
        "ano": 1900
    }
    """;
        Gson gson = new Gson();
        LivroRequestDtoToPatch dto = gson.fromJson(jsonManual, LivroRequestDtoToPatch.class);
        
        serv.atualizar(dto);

        
    }

}
