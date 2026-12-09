package com.dahorta.cap21_strategy;

import java.math.BigDecimal;

public class DemoStrategy {
    public static void main(String[] args) {
        BigDecimal subtotal = new BigDecimal("54.00");
        BigDecimal frete = new BigDecimal("7.90");

        Cupom dezPorcento = new Cupom("HORTA10", new DescontoPercentual(new BigDecimal("0.10")));
        Cupom menosCinco = new Cupom("MENOS5", new DescontoValorFixo(new BigDecimal("5.00")));
        Cupom freteGratis = new Cupom("FRETEOFF", new DescontoFreteGratis());

        System.out.println("10% de 54.00: " + dezPorcento.descontoPara(subtotal, frete));
        System.out.println("Fixo 5.00: " + menosCinco.descontoPara(subtotal, frete));
        System.out.println("Frete gratis: " + freteGratis.descontoPara(subtotal, frete));

        // Troca em tempo de execucao
        dezPorcento.setEstrategia(new DescontoFreteGratis());
        System.out.println("HORTA10 trocado para frete gratis: " + dezPorcento.descontoPara(subtotal, frete));
    }
}
