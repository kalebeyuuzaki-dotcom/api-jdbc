package com.biblioteca.model;

public class Livro {
    // Atributos
    private int id;
    private String nome;
    private String genero;
    private int ano;

    // Construtor 
    public Livro(int id, String nome, String genero, int ano) {
        this.nome = nome;
        this.genero = genero;
        this.ano = ano;
    }

    // Getters e Setters
    public int getId() {return this.id;}
    public void setId(int id) {this.id = id;}

    public String getNome() {return this.nome;}
    public void setNome(String nome) {this.nome = nome;}

    public String getGenero() {return this.genero;}
    public void setGenero(String genero) {this.genero = genero;}

    public int getAno() {return this.ano;}
    public void setAno(int ano) {this.ano = ano;}

}
