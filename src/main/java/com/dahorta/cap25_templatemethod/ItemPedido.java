package com.dahorta.cap25_templatemethod;

import java.math.BigDecimal;

public class ItemPedido {
    private final String nome;
    private final BigDecimal precoUnitario;
    private final int quantidade;

    public ItemPedido(String nome, BigDecimal precoUnitario, int quantidade) {
        this.nome = nome;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }

    public BigDecimal subtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public String getNome() {
        return nome;
    }
}
