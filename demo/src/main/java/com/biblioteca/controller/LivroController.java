package com.biblioteca.controller;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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
                InputStream is = exchange.getRequestBody(); // pega body da do método HTTP
                String json = new String(is.readAllBytes(), StandardCharsets.UTF_8); // Lê os dados do body e converte em 
                
                // Converte a String json para o DTO
                LivroRequestDTO dto = gson.fromJson(json, LivroRequestDTO.class);

                livroService.salvar(dto); // Valida o livro e salva no banco.

                String resposta = "{\"mensagem\": \"Livro criado com sucesso!\"}"; // cria a resposta de sucesso
                // para colocar no cabeçalho de resposta HTTP
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(201, resposta.getBytes(StandardCharsets.UTF_8).length);

                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(resposta.getBytes(StandardCharsets.UTF_8));
                }

            } catch (Exception e) {
                // Se der erro no banco ou no parse do JSON, retorna 500
                String erro = "{\"erro\": \"" + e.getMessage() + "\"}";
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(500, erro.getBytes(StandardCharsets.UTF_8).length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(erro.getBytes(StandardCharsets.UTF_8));
                }
            }
        } else {
            exchange.sendResponseHeaders(405, -1);
        }
    }

}
