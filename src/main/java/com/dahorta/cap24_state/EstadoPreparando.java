package com.dahorta.cap24_state;

public class EstadoPreparando implements EstadoPedido {
    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoPronto());
    }

    @Override
    public String nome() {
        return "PREPARANDO";
    }
}
