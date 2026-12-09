package com.dahorta.cap28_mediator;

public class Cozinha extends Colega {
    public Cozinha() {
        super("Cozinha");
    }

    public void marcarPronto() {
        System.out.println("[Cozinha] Pedido marcado como PRONTO.");
        if (mediador != null) {
            mediador.notificar(this, "PRONTO");
        }
    }
}
