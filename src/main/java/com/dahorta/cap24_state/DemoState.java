package com.dahorta.cap24_state;

public class DemoState {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("ped-202");
        System.out.println(pedido.statusAtual());
        pedido.avancar();
        System.out.println(pedido.statusAtual());
        pedido.avancar();
        System.out.println(pedido.statusAtual());
        pedido.avancar();
        System.out.println(pedido.statusAtual());
        pedido.avancar();
        System.out.println(pedido.statusAtual());
        pedido.avancar(); // estado final
    }
}
