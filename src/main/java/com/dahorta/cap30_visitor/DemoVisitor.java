package com.dahorta.cap30_visitor;

import java.math.BigDecimal;

public class DemoVisitor {
    public static void main(String[] args) {
        FichaTecnica ficha = new FichaTecnica();
        ficha.adicionar(new Insumo("Arroz", new BigDecimal("0.200"), new BigDecimal("8.00")));
        ficha.adicionar(new Insumo("Grao de bico", new BigDecimal("0.150"), new BigDecimal("12.00")));
        ficha.adicionar(new Embalagem("Bowl Kraft", new BigDecimal("0.90")));

        VisitanteCusto custo = new VisitanteCusto();
        ficha.percorrer(custo);
        System.out.println("CMV Total: " + custo.getTotal()); // 4.30

        VisitanteRelatorio relatorio = new VisitanteRelatorio();
        ficha.percorrer(relatorio);
        System.out.println(relatorio.getTexto());
    }
}
