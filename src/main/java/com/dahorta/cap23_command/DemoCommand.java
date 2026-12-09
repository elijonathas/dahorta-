package com.dahorta.cap23_command;

public class DemoCommand {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("ped-101", StatusPedido.RECEBIDO);
        GerenciadorComandos gerenciador = new GerenciadorComandos();

        gerenciador.executar(new AvancarStatusComando(pedido)); // -> PREPARANDO
        gerenciador.executar(new AvancarStatusComando(pedido)); // -> PRONTO
        System.out.println("Status atual: " + pedido.getStatus());

        gerenciador.desfazerUltimo(); // volta para PREPARANDO
        System.out.println("Status apos desfazer: " + pedido.getStatus());

        gerenciador.executar(new CancelarPedidoComando(pedido));
        System.out.println("Status final: " + pedido.getStatus());
    }
}
