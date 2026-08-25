package com.biblioteca.model;

public class Livro {
    private Long id;
    private String titulo;
    private String genero;
    private int ano;
    
    public Livro() {}

    public Livro(Long id, String titulo, String genero, int ano) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.ano = ano;
    }

    public Long getId() { return this.id;}
    public String getTitulo() { return this.titulo; }
    public String getGenero() { return this.genero; }
    public int getAno() { return this.ano; }

    public void setId(Long id) { this.id = id;}
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAno(int ano) { this.ano = ano; }
    
}    
