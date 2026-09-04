package com.biblioteca;

import com.biblioteca.model.Livro;
import com.biblioteca.repository.impl.LivroRepositoryMySQL;

public class Testes {
    public static void main(String[] args) {

        LivroRepositoryMySQL repo = new LivroRepositoryMySQL();
        Livro livro = new Livro();
        
        livro.setTitulo("Teste. ");
        livro.setGenero("testando");
        livro.setAno(null);
        livro.setId(4);
        repo.atualizar(livro);
    }

}
