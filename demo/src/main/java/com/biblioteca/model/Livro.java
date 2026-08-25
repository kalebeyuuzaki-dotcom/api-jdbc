package com.biblioteca.model;

public class Livro {
    private String titulo;
    private String genero;
    private int ano;

    public Livro() {}

    public Livro(String titulo, String genero, int ano) {
        this.titulo = titulo;
        this.genero = genero;
        this.ano = ano;
    }

    public String getTitulo() { return this.titulo; }
    public String getGenero() { return this.genero; }
    public int getAno() { return this.ano; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAno(int ano) { this.ano = ano; }
}    
