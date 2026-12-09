package com.dahorta.cap28_mediator;

public class Motoboy extends Colega {
    public Motoboy() {
        super("Motoboy");
    }

    public void acionar() {
        System.out.println("[Motoboy] Acionado para retirada.");
    }

    public void sairParaEntrega() {
        System.out.println("[Motoboy] Saiu para entrega.");
        if (mediador != null) {
            mediador.notificar(this, "A_CAMINHO");
        }
    }

    public void entregar() {
        System.out.println("[Motoboy] Pedido entregue.");
        if (mediador != null) {
            mediador.notificar(this, "ENTREGUE");
        }
    }
}
