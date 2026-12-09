package com.dahorta.cap28_mediator;

public abstract class Colega {
    protected Mediador mediador;
    protected final String nome;

    protected Colega(String nome) {
        this.nome = nome;
    }

    public void definirMediador(Mediador mediador) {
        this.mediador = mediador;
    }

    public String getNome() {
        return nome;
    }
}
