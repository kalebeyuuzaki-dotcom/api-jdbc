package com.biblioteca.controller;

import java.util.List;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.net.URLDecoder;
import com.google.gson.Gson;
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
        String metodo = exchange.getRequestMethod();

        try {
            switch (metodo) {
                case "POST":
                    processarPost(exchange);
                    break;
                case "GET":
                    processarGet(exchange);
                    break;
                default:
                    exchange.sendResponseHeaders(405, -1);
                    break;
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
        URI requestURI = exchange.getRequestURI();
        String query = requestURI.getQuery();
        String titulo = extrairParametro(query, "titulo");

        // Instancia o DTO diretamente com o parâmetro capturado (ou null/vazio)
        LivroRequestDTO dto = new LivroRequestDTO(titulo, null, 0);

        // A validação de busca vazia é delegada para a Service/Repository
        List<LivroResponseDTO> livroResponseDTOs = livroService.buscar(dto);

        String respostaJson = gson.toJson(livroResponseDTOs);
        enviarResposta(exchange, 200, respostaJson);
    }

    private String extrairParametro(String query, String parametro) {
        if (query == null || query.isEmpty()) return null;

        for (String pair : query.split("&")) {
            String[] keyVal = pair.split("=");
            if (keyVal.length > 1 && keyVal[0].equalsIgnoreCase(parametro)) {
                return URLDecoder.decode(keyVal[1], StandardCharsets.UTF_8);
            }
        }
        return null;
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
        java.util.Map<String, String> erroMap = new java.util.HashMap<>();
        erroMap.put("erro", mensagemErro != null ? mensagemErro : "Erro interno no servidor");
        String erroJson = gson.toJson(erroMap);
        enviarResposta(exchange, 500, erroJson);
    }
}