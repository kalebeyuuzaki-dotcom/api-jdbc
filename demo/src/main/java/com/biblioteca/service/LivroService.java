package main.java.com.biblioteca.service;

import main.java.com.biblioteca.repository.LivroRepository;

import java.time.Year;

import com.biblioteca.model;
import com.biblioteca.model.Livro;

public class LivroService {
    private final LivroRepository repository;

    public LivroService() {
        this.repository = new LivroRepository();        
    }

    // 1. Salva livro com validações
    public Livro salvar(Livro livro) {
        validarLivro(livro);
        return repository.salvar(livro);
    }

    // Método Privado para Regras de Validação
    private void validarLivro(Livro livro) {
        if (livro == null) {
            throw new IllegalArgumentException("O livro não pode ser nulo.");
        }
        if (livro.getNome() == null || livro.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do livro é obrigatório.");
        }
        if (livro.getGenero() == null || livro.getGenero().trim().isEmpty()) {
            throw new IllegalArgumentException("O gênero do livro é obrigatório.");
        }

        int anoAtual = Year.now().getValue();
        if (livro.getAno() <= 0 || livro.getAno() > anoAtual) {
            throw new IllegalArgumentException("O ano do livro deve ser um valor válido (entre 1 e " + anoAtual + ").");
        }
    }
}
