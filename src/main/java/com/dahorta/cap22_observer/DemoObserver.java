package com.dahorta.cap22_observer;

public class DemoObserver {
    public static void main(String[] args) {
        PedidoObservavel pedido = new PedidoObservavel("pedido-42", StatusPedido.RECEBIDO);
        pedido.adicionar(new PainelCozinha());
        pedido.adicionar(new AppMotoboy());
        pedido.adicionar(new TelaCliente());

        pedido.mudarStatus(StatusPedido.PREPARANDO);
        pedido.mudarStatus(StatusPedido.PRONTO);
        pedido.mudarStatus(StatusPedido.A_CAMINHO);
        pedido.mudarStatus(StatusPedido.ENTREGUE);
    }
}
