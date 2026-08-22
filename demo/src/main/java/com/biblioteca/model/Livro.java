package com.biblioteca.model;

public class Livro {
    // Atributos
    private final int id;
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

    // Getters e Setters
    public int getId() {return this.id;}

    public String getNome() {return this.nome;}
    public String setNome(String nome) {return this.nome = nome;}

    public String getGenero() {return this.genero;}
    public String setGenero(String genero) {return this.genero = genero;}

    public int getAno() {return this.ano;}
    public int setAno(int ano) {return this.ano = ano;}
    
}
