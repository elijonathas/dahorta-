package com.dahorta.cap30_visitor;

import java.math.BigDecimal;

public class Embalagem implements ElementoFicha {
    private final String descricao;
    private final BigDecimal custoFixo;

    public Embalagem(String descricao, BigDecimal custoFixo) {
        this.descricao = descricao;
        this.custoFixo = custoFixo;
    }

    public String getDescricao() {
        return descricao;
    }

    public BigDecimal getCustoFixo() {
        return custoFixo;
    }

    @Override
    public void aceitar(VisitanteFicha visitante) {
        visitante.visitar(this);
    }
}
