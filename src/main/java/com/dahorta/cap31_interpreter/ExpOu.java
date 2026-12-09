package com.dahorta.cap31_interpreter;

public class ExpOu implements Expressao {
    private final Expressao esquerda;
    private final Expressao direita;

    public ExpOu(Expressao esquerda, Expressao direita) {
        this.esquerda = esquerda;
        this.direita = direita;
    }

    @Override
    public boolean interpretar(ProdutoFiltro produto) {
        return esquerda.interpretar(produto) || direita.interpretar(produto);
    }
}
