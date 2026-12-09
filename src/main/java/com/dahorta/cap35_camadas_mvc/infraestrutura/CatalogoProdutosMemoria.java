package com.dahorta.cap35_camadas_mvc.infraestrutura;

import com.dahorta.cap35_camadas_mvc.dominio.CatalogoProdutos;
import com.dahorta.cap35_camadas_mvc.dominio.Produto;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogoProdutosMemoria implements CatalogoProdutos {
    private final Map<String, Produto> produtos = new ConcurrentHashMap<>();

    public void registrar(Produto produto) {
        produtos.put(produto.getId(), produto);
    }

    @Override
    public Optional<Produto> porId(String id) {
        return Optional.ofNullable(produtos.get(id));
    }
}
