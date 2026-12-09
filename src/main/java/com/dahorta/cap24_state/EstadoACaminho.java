package com.dahorta.cap24_state;

public class EstadoACaminho implements EstadoPedido {
    @Override
    public void avancar(Pedido pedido) {
        pedido.setEstado(new EstadoEntregue());
    }

    @Override
    public String nome() {
        return "A_CAMINHO";
    }
}
