package com.dahorta.cap20_flyweight;

import java.math.BigDecimal;

// Guarda referencia ao Insumo compartilhado e o estado extrinseco (quantidade).
public class ItemFicha {
    private final Insumo insumo;
    private final BigDecimal quantidade;

    public ItemFicha(Insumo insumo, BigDecimal quantidade) {
        this.insumo = insumo;
        this.quantidade = quantidade;
    }

    public Insumo getInsumo() {
        return insumo;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }
}
