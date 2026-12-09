package com.dahorta.cap24_state;

public class EstadoRecebido implements EstadoPedido {
    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoPreparando());
    }

    @Override
    public String nome() {
        return "RECEBIDO";
    }
}
