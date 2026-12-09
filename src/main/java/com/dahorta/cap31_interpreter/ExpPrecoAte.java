package com.dahorta.cap31_interpreter;

import java.math.BigDecimal;

public class ExpPrecoAte implements Expressao {
    private final BigDecimal limite;

    public ExpPrecoAte(BigDecimal limite) {
        this.limite = limite;
    }

    @Override
    public boolean interpretar(ProdutoFiltro produto) {
        return produto.getPreco().compareTo(limite) <= 0;
    }
}
