package com.dahorta.cap26_chain;

public class Requisicao {
    private final String origem;
    private final String tokenAuth;
    private final String corpo;

    public Requisicao(String origem, String tokenAuth, String corpo) {
        this.origem = origem;
        this.tokenAuth = tokenAuth;
        this.corpo = corpo;
    }

    public String getOrigem() {
        return origem;
    }

    public String getTokenAuth() {
        return tokenAuth;
    }

    public String getCorpo() {
        return corpo;
    }
}
