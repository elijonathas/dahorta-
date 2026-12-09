package com.dahorta.cap21_strategy;

import java.math.BigDecimal;

public class Cupom {
    private final String codigo;
    private EstrategiaDesconto estrategia;

    public Cupom(String codigo, EstrategiaDesconto estrategia) {
        this.codigo = codigo;
        this.estrategia = estrategia;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setEstrategia(EstrategiaDesconto estrategia) {
        this.estrategia = estrategia;
    }

    public BigDecimal descontoPara(BigDecimal subtotal, BigDecimal frete) {
        if (estrategia == null) {
            return BigDecimal.ZERO;
        }
        return estrategia.calcular(subtotal, frete);
    }
}
