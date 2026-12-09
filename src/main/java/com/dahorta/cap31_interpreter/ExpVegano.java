package com.dahorta.cap31_interpreter;

public class ExpVegano implements Expressao {
    @Override
    public boolean interpretar(ProdutoFiltro produto) {
        return produto.isVegano();
    }
}
