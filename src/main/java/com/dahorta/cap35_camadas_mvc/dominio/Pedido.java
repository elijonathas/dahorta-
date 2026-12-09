package com.dahorta.cap35_camadas_mvc.dominio;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {
    private final String id;
    private final List<ItemPedido> itens = new ArrayList<>();

    public Pedido(String id) {
        this.id = Objects.requireNonNull(id);
    }

    public String getId() { return id; }

    public void adicionarItem(Produto produto, int quantidade) {
        itens.add(new ItemPedido(produto, quantidade));
    }

    public BigDecimal total() {
        return itens.stream()
                .map(ItemPedido::subtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
