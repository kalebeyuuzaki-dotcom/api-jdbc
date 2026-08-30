package com.biblioteca.controller;

import com.google.gson.Gson;
import java.util.List;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.dto.LivroResponseDTO;
import com.biblioteca.service.LivroService;

public class LivroController implements HttpHandler {
    private final LivroService livroService;
    private final Gson gson = new Gson();

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // 1. Salva novo livro no banco
        if ("POST".equals(exchange.getRequestMethod())) {
            try {
                InputStream is = exchange.getRequestBody(); // pega body da do método HTTP
                String json = new String(is.readAllBytes(), StandardCharsets.UTF_8); // Lê os dados do body e converte
                                                                                     // em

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
        // 2. Busca livro por título ou parte dele
        if ("GET".equals(exchange.getRequestMethod())) {
            try {
                InputStream is = exchange.getRequestBody();
                String json = new String(is.readAllBytes(), StandardCharsets.UTF_8);

                LivroRequestDTO dto = gson.fromJson(json, LivroRequestDTO.class);

                List<LivroResponseDTO> livroResponseDTOs = livroService.buscar(dto);

                String respostaJson = gson.toJson(livroResponseDTOs);

                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, respostaJson.getBytes(StandardCharsets.UTF_8).length);

                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(respostaJson.getBytes(StandardCharsets.UTF_8));
                }
            } catch (Exception e) {
                String erro = "{\"erro\": \"" + e.getMessage() + "\"}";
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                exchange.sendResponseHeaders(500, erro.getBytes(StandardCharsets.UTF_8).length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(erro.getBytes(StandardCharsets.UTF_8));
                }
            }
        }
    }

}
