package com.nicole.folhapagamento;

import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(8080);

        // 1.
        app.get("/hello", ctx -> ctx.result("Hello, Javalin!"));

        // 2.
        app.get("/status", ctx -> {
            String timestamp = java.time.Instant.now().toString();
            String json = "{'status':'ok','timestamp':'" + timestamp + "'}";
            ctx.result(json).contentType("application/json");
        });

        // 3.
        app.post("/echo", ctx -> {
            String body = ctx.body();
            ctx.result(body).contentType("application/json");
        });

        // 4.
        app.get("/saudacao/{nome}", ctx -> {
            String nome = ctx.pathParam("nome");
            String json = "{'mensagem':'Olá, " + nome + "!'}";
            ctx.result(json).contentType("application/json");
        });

        System.out.println("Servidor rodando em http://localhost:8080");
    }
}