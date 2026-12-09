package com.dahorta.cap29_memento;

import java.math.BigDecimal;

public class DemoMemento {
    public static void main(String[] args) {
        FichaTecnica ficha = new FichaTecnica("Bowl Vegano", new BigDecimal("12.50"), 1);
        HistoricoFichas historico = new HistoricoFichas();

        historico.salvar(ficha.salvar());
        ficha.editar(new BigDecimal("14.00"), 2);
        historico.salvar(ficha.salvar());
        ficha.editar(new BigDecimal("16.75"), 3);

        System.out.println("Atual: " + ficha);
        ficha.restaurar(historico.desfazer());
        System.out.println("1o desfazer: " + ficha);
        ficha.restaurar(historico.desfazer());
        System.out.println("2o desfazer: " + ficha);
    }
}
