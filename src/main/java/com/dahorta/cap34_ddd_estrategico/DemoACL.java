package com.dahorta.cap34_ddd_estrategico;

import java.util.List;

public class DemoACL {
    public static void main(String[] args) {
        List<ProdutoExterno> dadosExternos = List.of(
                new ProdutoExterno("fb-101", "Bowl Vegano Especial", 2650L),
                new ProdutoExterno("fb-102", "Suco Verde Detox", 1150L)
        );

        CatalogoProdutos catalogo = new CatalogoExternoACL(dadosExternos);
        catalogo.listarTodos().forEach(p -> System.out.println("Produto traduzido: " + p));
        catalogo.buscarPorId("fb-101").ifPresent(p -> System.out.println("Busca por ID: " + p));
    }
}
