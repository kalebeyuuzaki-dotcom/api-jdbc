package com.biblioteca.dto;

public record LivroRequestDtoToPatch(
    Long id,
    String titulo,
    String genero,
    Integer ano
) {

}
