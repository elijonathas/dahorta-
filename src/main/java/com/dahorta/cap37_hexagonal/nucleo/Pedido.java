package com.dahorta.cap37_hexagonal.nucleo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Pedido {
    private final String id;
    private final List<BigDecimal> subtotais = new ArrayList<>();

    public Pedido(String id) {
        this.id = Objects.requireNonNull(id);
    }

    public String getId() { return id; }

    public void adicionar(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        subtotais.add(produto.getPreco().multiply(BigDecimal.valueOf(quantidade)));
    }

    public BigDecimal total() {
        return subtotais.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
