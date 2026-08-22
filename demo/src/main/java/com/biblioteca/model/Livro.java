package com.biblioteca.model;

public class Livro {
    // Atributos
    private int id;
    private String nome;
    private String genero;
    private int ano;

    // Construtor 
    public Livro(int id, String nome, String genero, int ano) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
    }
}
