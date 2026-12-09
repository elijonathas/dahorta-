package com.dahorta.cap27_iterator;

import java.math.BigDecimal;

public class DemoIterator {
    public static void main(String[] args) {
        Carrinho carrinho = new Carrinho();
        carrinho.adicionar(new ItemPedido("Bowl Vegano", new BigDecimal("30.00")));
        carrinho.adicionar(new ItemPedido("Suco Verde", new BigDecimal("18.00")));
        carrinho.adicionar(new ItemPedido("Wrap", new BigDecimal("34.00")));

        BigDecimal total = BigDecimal.ZERO;
        Iterador<ItemPedido> it = carrinho.iterador();
        while (it.temProximo()) {
            ItemPedido item = it.proximo();
            total = total.add(item.getValor());
        }
        System.out.println("Subtotal do carrinho: " + total); // 82.00
    }
}
