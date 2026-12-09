package com.dahorta.cap31_interpreter;

public class ExpSemGluten implements Expressao {
    @Override
    public boolean interpretar(ProdutoFiltro produto) {
        return produto.isSemGluten();
    }
}
