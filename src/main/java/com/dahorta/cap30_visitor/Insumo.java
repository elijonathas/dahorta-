package com.dahorta.cap30_visitor;

import java.math.BigDecimal;

public class Insumo implements ElementoFicha {
    private final String nome;
    private final BigDecimal quantidade;
    private final BigDecimal custoUnitario;

    public Insumo(String nome, BigDecimal quantidade, BigDecimal custoUnitario) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.custoUnitario = custoUnitario;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public BigDecimal getCustoUnitario() {
        return custoUnitario;
    }

    @Override
    public void aceitar(VisitanteFicha visitante) {
        visitante.visitar(this);
    }
}
