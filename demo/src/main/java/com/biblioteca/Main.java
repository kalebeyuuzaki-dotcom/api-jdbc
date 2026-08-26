package com.biblioteca;

import com.biblioteca.model.Livro;
import com.biblioteca.repository.LivroRepository;

public class Main {

    public static void main(String[] args) {

        Livro mod = new Livro(1, "O Senhor dos Anéis", "Ficcção", 1980);
        LivroRepository rep = new LivroRepository();
        rep.criar(mod);



    }
}