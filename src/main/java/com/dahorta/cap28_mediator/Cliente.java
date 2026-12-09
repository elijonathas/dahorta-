package com.dahorta.cap28_mediator;

public class Cliente extends Colega {
    public Cliente() {
        super("Cliente");
    }

    public void avisar(String mensagem) {
        System.out.println("[Cliente] Notificacao: " + mensagem);
    }
}
