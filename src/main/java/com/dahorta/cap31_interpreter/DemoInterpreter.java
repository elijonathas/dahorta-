package com.dahorta.cap31_interpreter;

import java.math.BigDecimal;
import java.util.List;

public class DemoInterpreter {
    public static void main(String[] args) {
        List<ProdutoFiltro> cardapio = List.of(
                new ProdutoFiltro("Bowl Vegano", true, true, new BigDecimal("26.00")),
                new ProdutoFiltro("Suco Verde", true, true, new BigDecimal("14.00")),
                new ProdutoFiltro("Salada Caesar", false, false, new BigDecimal("14.50")),
                new ProdutoFiltro("Wrap Vegano", true, false, new BigDecimal("35.00"))
        );

        Expressao veganoAte30 = new ExpE(new ExpVegano(), new ExpPrecoAte(new BigDecimal("30.00")));
        Expressao semGlutenOuAte15 = new ExpOu(new ExpSemGluten(), new ExpPrecoAte(new BigDecimal("15.00")));

        System.out.println("=== Vegano E ate 30.00 ===");
        cardapio.stream().filter(veganoAte30::interpretar).forEach(p -> System.out.println("- " + p.getNome()));

        System.out.println("=== Sem gluten OU ate 15.00 ===");
        cardapio.stream().filter(semGlutenOuAte15::interpretar).forEach(p -> System.out.println("- " + p.getNome()));
    }
}
