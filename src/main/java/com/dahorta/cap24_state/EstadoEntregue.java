package com.dahorta.cap24_state;

public class EstadoEntregue implements EstadoPedido {
    @Override
    public void avancar(Pedido pedido) {
        System.out.println("Pedido " + pedido.getId() + " ja foi ENTREGUE e nao pode avancar.");
    }

    @Override
    public String nome() {
        return "ENTREGUE";
    }
}
