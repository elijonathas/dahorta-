package com.dahorta.cap21_strategy;

import java.math.BigDecimal;

@FunctionalInterface
public interface EstrategiaDesconto {
    BigDecimal calcular(BigDecimal subtotal, BigDecimal frete);
}
