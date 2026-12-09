package com.dahorta.cap35_camadas_mvc;

import com.dahorta.cap35_camadas_mvc.aplicacao.CriarPedidoComando;
import com.dahorta.cap35_camadas_mvc.aplicacao.CriarPedidoServico;
import com.dahorta.cap35_camadas_mvc.aplicacao.ResumoPedido;
import com.dahorta.cap35_camadas_mvc.apresentacao.PedidoController;
import com.dahorta.cap35_camadas_mvc.dominio.Produto;
import com.dahorta.cap35_camadas_mvc.infraestrutura.CatalogoProdutosMemoria;
import com.dahorta.cap35_camadas_mvc.infraestrutura.PedidoRepositorioMemoria;
import java.math.BigDecimal;
import java.util.List;

public class DemoCamadas {
    public static void main(String[] args) {
        CatalogoProdutosMemoria catalogo = new CatalogoProdutosMemoria();
        catalogo.registrar(new Produto("1", "Bowl Vegano", new BigDecimal("26.50")));
        catalogo.registrar(new Produto("2", "Suco Verde", new BigDecimal("11.50")));

        PedidoRepositorioMemoria repositorio = new PedidoRepositorioMemoria();
        CriarPedidoServico servico = new CriarPedidoServico(catalogo, repositorio);
        PedidoController controller = new PedidoController(servico);

        ResumoPedido resumo = controller.criar("ped-100", List.of(
                new CriarPedidoComando.ItemSolicitado("1", 1),
                new CriarPedidoComando.ItemSolicitado("2", 2)
        ));
        System.out.println("Resposta do controller (Model de apresentacao): " + resumo);
    }
}
