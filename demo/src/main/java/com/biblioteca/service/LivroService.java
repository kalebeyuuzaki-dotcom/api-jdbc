package com.biblioteca.service;

import com.biblioteca.repository.LivroRepository;

public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    
}
