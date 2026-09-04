package com.biblioteca.model;

import java.time.LocalDate;

public class Livro {
    private long id;
    private String titulo;
    private String genero;
    private Integer ano;
    private LocalDate dataCriacao;
    
    public Livro() {}

    public Livro(long id, String titulo, String genero, Integer ano) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.ano = ano;
        this.dataCriacao = LocalDate.now();
    }

    public long getId() { return this.id;}
    public String getTitulo() { return this.titulo; }
    public String getGenero() { return this.genero; }
    public Integer getAno() { return this.ano; }
    public LocalDate getDataCriacao() { return this.dataCriacao; }

    public void setId(long id) { this.id = id;}
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setAno(Integer ano) { this.ano = ano; }
    public void setDataCriacao() { this.dataCriacao = LocalDate.now(); } // 
    
}    
