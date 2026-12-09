package com.dahorta.cap24_state;

public class EstadoPronto implements EstadoPedido {
    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoACaminho());
    }

    @Override
    public String nome() {
        return "PRONTO";
    }
}
