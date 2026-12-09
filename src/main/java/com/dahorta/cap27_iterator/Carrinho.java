package com.dahorta.cap27_iterator;

import java.util.ArrayList;
import java.util.List;

public class Carrinho implements Agregado<ItemPedido> {
    private final List<ItemPedido> itens = new ArrayList<>();

    public void adicionar(ItemPedido item) {
        itens.add(item);
    }

    @Override
    public Iterador<ItemPedido> iterador() {
        return new CarrinhoIterador(List.copyOf(itens));
    }
}
