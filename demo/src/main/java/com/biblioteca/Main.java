package com.biblioteca;

import java.io.IOException;
import java.net.InetSocketAddress;
import com.biblioteca.repository.impl.LivroRepositoryMySQL;
import com.biblioteca.service.LivroService;
import com.biblioteca.controller.*;
import com.sun.net.httpserver.HttpServer;
import com.biblioteca.repository.*;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Instancia as dependências de trás para frente
            LivroRepository repository = new LivroRepositoryMySQL();
            LivroService service = new LivroService(repository);
            LivroController controller = new LivroController(service);

            // 2. Cria o servidor HTTP na porta 8080
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            // 3. Vincula a rota "/api/livros" ao seu controller
            server.createContext("/api/criar-livro", controller);
            server.createContext("/api/buscar-livro", controller);

            // 4. Inicia o servidor
            server.setExecutor(null); // Usa o executor padrão
            server.start();
            
            System.out.println("🚀 Servidor Java executando com sucesso em http://localhost:8080");
            System.out.println("Aguardando requisições POST na rota /api/criar-livro...");
            System.out.println("Aguardando requisições GET na rota /api/buscar/livro...");

        } catch (IOException e) {
            System.err.println("Erro ao iniciar o servidor: " + e.getMessage());
        }
    }
}
