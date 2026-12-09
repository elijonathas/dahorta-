package com.dahorta.cap27_iterator;

import java.math.BigDecimal;

public class ItemPedido {
    private final String nome;
    private final BigDecimal valor;

    public ItemPedido(String nome, BigDecimal valor) {
        this.nome = nome;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getValor() {
        return valor;
    }
}
