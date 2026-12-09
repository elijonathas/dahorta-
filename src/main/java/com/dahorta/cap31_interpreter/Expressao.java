package com.dahorta.cap31_interpreter;

@FunctionalInterface
public interface Expressao {
    boolean interpretar(ProdutoFiltro produto);
}
