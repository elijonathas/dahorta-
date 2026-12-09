package com.dahorta.cap23_command;

public class CancelarPedidoComando implements Comando {
    private final Pedido pedido;
    private StatusPedido statusAnterior;

    public CancelarPedidoComando(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        this.statusAnterior = pedido.getStatus();
        pedido.definirStatus(StatusPedido.CANCELADO);
    }

    @Override
    public void desfazer() {
        if (statusAnterior != null) {
            pedido.definirStatus(statusAnterior);
        }
    }

    @Override
    public String descricao() {
        return "CancelarPedido(" + pedido.getId() + ")";
    }
}
