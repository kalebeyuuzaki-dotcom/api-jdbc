package com.biblioteca.controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.service.LivroService;
import com.google.gson.Gson;

public class LivroController implements HttpHandler {
    private final LivroService livroService;
    private final Gson gson = new Gson();

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }
 
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        if ("POST".equals(exchange.getRequestMethod())) {
            try {
                InputStream is = exchange.getRequestBody(); // converte os dados em byts
                String json = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                // Converte a String json para o DTO
                LivroRequestDTO dto = gson.fromJson(json, LivroRequestDTO.class);

                
            }
        }
    }

}
