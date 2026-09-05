package com.biblioteca.dto;

public record LivroRequestDTO(
    String titulo, 
    String genero, 
    Integer ano
) {

}