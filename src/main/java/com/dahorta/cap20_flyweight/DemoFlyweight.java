package com.dahorta.cap20_flyweight;

import java.math.BigDecimal;
import java.util.List;

public class DemoFlyweight {
    public static void main(String[] args) {
        FabricaInsumos fabrica = new FabricaInsumos();

        Insumo quinoaBowl = fabrica.obter("Quinoa", "g", List.of());
        Insumo quinoaSalada = fabrica.obter("Quinoa", "g", List.of());
        Insumo graoBico = fabrica.obter("Grao de bico", "g", List.of());

        ItemFicha noBowl = new ItemFicha(quinoaBowl, new BigDecimal("80"));
        ItemFicha naSalada = new ItemFicha(quinoaSalada, new BigDecimal("50"));
        ItemFicha extraGrao = new ItemFicha(graoBico, new BigDecimal("120"));

        System.out.println("Mesma instancia de Quinoa? " + (quinoaBowl == quinoaSalada));
        System.out.println("Total de insumos distintos na fabrica: " + fabrica.totalInsumosDistintos());
        System.out.println(noBowl.getInsumo().getNome() + ": " + noBowl.getQuantidade() + noBowl.getInsumo().getUnidade());
        System.out.println(naSalada.getInsumo().getNome() + ": " + naSalada.getQuantidade() + naSalada.getInsumo().getUnidade());
        System.out.println(extraGrao.getInsumo().getNome() + ": " + extraGrao.getQuantidade() + extraGrao.getInsumo().getUnidade());
    }
}
