package com.biblioteca.controller;

import com.google.gson.Gson;
import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.net.URLDecoder;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.biblioteca.dto.LivroRequestDTO;
import com.biblioteca.dto.LivroResponseDTO;
import com.biblioteca.service.impl.LivroService;

public class LivroController implements HttpHandler {
    private final LivroService livroService;
    private final Gson gson = new Gson();

    public LivroController(LivroService livroService) {
        this.livroService = livroService;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String metodo = exchange.getRequestMethod();

        try {
            if ("POST".equals(metodo)) {
                processarPost(exchange);
            } else if ("GET".equals(metodo)) {
                processarGet(exchange);
            } else {
                exchange.sendResponseHeaders(405, -1); // Method Not Allowed
            }
        } catch (Exception e) {
            enviarErro(exchange, e.getMessage());
        } finally {
            exchange.close();
        }
    }

    private void processarPost(HttpExchange exchange) throws Exception {
        InputStream is = exchange.getRequestBody();
        String json = new String(is.readAllBytes(), StandardCharsets.UTF_8);

        LivroRequestDTO dto = gson.fromJson(json, LivroRequestDTO.class);
        livroService.salvar(dto);

        String resposta = "{\"mensagem\": \"Livro criado com sucesso!\"}";
        enviarResposta(exchange, 201, resposta);
    }

    private void processarGet(HttpExchange exchange) throws Exception {
        // Captura os parâmetros da URL (ex: ?titulo=O+Alquimista)
        URI requestURI = exchange.getRequestURI();
        String query = requestURI.getQuery();
        String titulo = "";

        if (query != null && query.contains("titulo=")) {
            // Extrai o valor do parâmetro 'titulo'
            titulo = query.split("titulo=")[1].split("&")[0];
            // Decodifica caracteres especiais da URL (como espaços e acentos)
            titulo = URLDecoder.decode(titulo, StandardCharsets.UTF_8);
        }

        // Cria um JSON temporário para o Gson preencher o DTO imutável
        String jsonFake = "{\"titulo\": \"" + titulo + "\"}";
        LivroRequestDTO dto = gson.fromJson(jsonFake, LivroRequestDTO.class);

        List<LivroResponseDTO> livroResponseDTOs = livroService.buscar(dto);
        String respostaJson = gson.toJson(livroResponseDTOs);

        enviarResposta(exchange, 200, respostaJson);
    }

    private void enviarResposta(HttpExchange exchange, int statusCode, String corpo) throws IOException {
        byte[] bytes = corpo.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }

    private void enviarErro(HttpExchange exchange, String mensagemErro) throws IOException {
        String erroJson = "{\"erro\": \"" + mensagemErro + "\"}";
        enviarResposta(exchange, 500, erroJson);
    }
}
