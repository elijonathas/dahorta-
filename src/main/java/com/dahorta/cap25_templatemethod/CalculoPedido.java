package com.dahorta.cap25_templatemethod;

import java.math.BigDecimal;
import java.util.List;

public abstract class CalculoPedido {

    // Template method fixo: define o roteiro do calculo total.
    public final BigDecimal calcularTotal(List<ItemPedido> itens, BigDecimal desconto) {
        BigDecimal subtotal = somarItens(itens);
        BigDecimal desc = desconto != null ? desconto : BigDecimal.ZERO;
        BigDecimal frete = calcularFrete(subtotal);
        BigDecimal total = subtotal.subtract(desc).add(frete);
        return total.max(BigDecimal.ZERO);
    }

    protected BigDecimal somarItens(List<ItemPedido> itens) {
        BigDecimal soma = BigDecimal.ZERO;
        if (itens != null) {
            for (ItemPedido item : itens) {
                soma = soma.add(item.subtotal());
            }
        }
        return soma;
    }

    // Passo variavel deixado para as subclasses.
    protected abstract BigDecimal calcularFrete(BigDecimal subtotal);
}
