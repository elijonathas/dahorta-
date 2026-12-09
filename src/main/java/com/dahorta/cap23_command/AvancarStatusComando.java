package com.dahorta.cap23_command;

public class AvancarStatusComando implements Comando {
    private final Pedido pedido;
    private StatusPedido statusAnterior;

    public AvancarStatusComando(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        this.statusAnterior = pedido.getStatus();
        StatusPedido proximo = switch (statusAnterior) {
            case RECEBIDO -> StatusPedido.PREPARANDO;
            case PREPARANDO -> StatusPedido.PRONTO;
            case PRONTO -> StatusPedido.A_CAMINHO;
            case A_CAMINHO -> StatusPedido.ENTREGUE;
            case ENTREGUE, CANCELADO -> statusAnterior;
        };
        pedido.definirStatus(proximo);
    }

    @Override
    public void desfazer() {
        if (statusAnterior != null) {
            pedido.definirStatus(statusAnterior);
        }
    }

    @Override
    public String descricao() {
        return "AvancarStatus(" + pedido.getId() + ")";
    }
}
