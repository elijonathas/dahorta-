package com.dahorta.cap27_iterator;

import java.util.List;

public class CarrinhoIterador implements Iterador<ItemPedido> {
    private final List<ItemPedido> itens;
    private int posicao = 0;

    public CarrinhoIterador(List<ItemPedido> itens) {
        this.itens = itens;
    }

    @Override
    public boolean temProximo() {
        return posicao < itens.size();
    }

    @Override
    public ItemPedido proximo() {
        ItemPedido item = itens.get(posicao);
        posicao++;
        return item;
    }
}
