package com.dahorta.cap37_hexagonal;

import com.dahorta.cap37_hexagonal.adaptadores.CatalogoProdutosMemoria;
import com.dahorta.cap37_hexagonal.adaptadores.NotificadorConsole;
import com.dahorta.cap37_hexagonal.adaptadores.PedidoRepositorioMemoria;
import com.dahorta.cap37_hexagonal.nucleo.CriarPedidoService;
import com.dahorta.cap37_hexagonal.nucleo.CriarPedidoUseCase;
import com.dahorta.cap37_hexagonal.nucleo.Produto;
import java.math.BigDecimal;
import java.util.List;

public class DemoHexagonal {
    public static void main(String[] args) {
        CatalogoProdutosMemoria catalogo = new CatalogoProdutosMemoria()
                .adicionar(new Produto("1", "Bowl Vegano", new BigDecimal("26.50")))
                .adicionar(new Produto("2", "Suco Verde", new BigDecimal("11.50")));

        CriarPedidoUseCase casoDeUso = new CriarPedidoService(
                catalogo,
                new PedidoRepositorioMemoria(),
                new NotificadorConsole()
        );

        CriarPedidoUseCase.Resumo resumo = casoDeUso.criar("hex-1", List.of(
                new CriarPedidoUseCase.ItemComando("1", 1),
                new CriarPedidoUseCase.ItemComando("2", 1)
        ));
        System.out.println("Resumo final: " + resumo);
    }
}
