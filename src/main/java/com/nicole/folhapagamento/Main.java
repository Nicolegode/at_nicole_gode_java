package com.nicole.folhapagamento;

import io.javalin.Javalin;

public class Main {
    public static void main(String[] args) {
        Javalin app = Javalin.create().start(8080);

        app.get("/hello", ctx -> ctx.result("Hello, Javalin!"));

        System.out.println("Servidor rodando em http://localhost:8080");
    }
}