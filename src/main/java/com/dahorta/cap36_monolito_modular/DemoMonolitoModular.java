package com.dahorta.cap36_monolito_modular;

import com.dahorta.cap36_monolito_modular.cardapio.CardapioModulo;
import com.dahorta.cap36_monolito_modular.pedidos.PedidosModulo;
import java.math.BigDecimal;

public class DemoMonolitoModular {
    public static void main(String[] args) {
        CardapioModulo cardapio = new CardapioModulo();
        cardapio.cadastrarItem("p1", "Bowl Vegano", new BigDecimal("26.50"), new BigDecimal("8.40"));

        PedidosModulo pedidos = new PedidosModulo(cardapio);
        BigDecimal subtotal = pedidos.calcularSubtotalItem("p1", 2);
        System.out.println("Subtotal via API publica do modulo Cardapio: R$ " + subtotal);
    }
}
