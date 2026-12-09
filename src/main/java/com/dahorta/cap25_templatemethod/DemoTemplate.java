package com.dahorta.cap25_templatemethod;

import java.math.BigDecimal;
import java.util.List;

public class DemoTemplate {
    public static void main(String[] args) {
        List<ItemPedido> itens = List.of(
                new ItemPedido("Bowl Vegano", new BigDecimal("27.00"), 2)
        );
        BigDecimal desconto = new BigDecimal("5.00");

        CalculoPedido entrega = new CalculoEntrega(new BigDecimal("7.90"));
        CalculoPedido retirada = new CalculoRetirada();

        System.out.println("Total entrega: " + entrega.calcularTotal(itens, desconto));   // 56.90
        System.out.println("Total retirada: " + retirada.calcularTotal(itens, desconto)); // 49.00
    }
}
