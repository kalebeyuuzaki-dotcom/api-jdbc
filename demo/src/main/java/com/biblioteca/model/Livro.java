package com.biblioteca.model;

import java.time.LocalDate;

public class Livro {
    private long id;
    private String titulo;
    private String genero;
    private int ano;
    private LocalDate dataCriacao;
    
    public Livro() {}

    public Livro(long id, String titulo, String genero, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.ano = ano;
        this.dataCriacao = LocalDate.now(); // Cria a data de criação do livro
    }

    public long getId() { return this.id;}
    public String getTitulo() { return this.titulo; }
    public String getGenero() { return this.genero; }
    public int getAno() { return this.ano; }
    public LocalDate getDataCriacao() { return this.dataCriacao; }

    public void setId(long id) { this.id = id;}
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAno(int ano) { this.ano = ano; }
    public void setDataCriacao(LocalDate dataCriacao) { this.dataCriacao = dataCriacao; }
    
}    
