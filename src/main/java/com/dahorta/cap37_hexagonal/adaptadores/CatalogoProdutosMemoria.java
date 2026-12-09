package com.dahorta.cap37_hexagonal.adaptadores;

import com.dahorta.cap37_hexagonal.nucleo.CatalogoProdutos;
import com.dahorta.cap37_hexagonal.nucleo.Produto;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class CatalogoProdutosMemoria implements CatalogoProdutos {
    private final Map<String, Produto> dados = new ConcurrentHashMap<>();

    public CatalogoProdutosMemoria adicionar(Produto p) {
        dados.put(p.getId(), p);
        return this;
    }

    @Override
    public Optional<Produto> porId(String id) {
        return Optional.ofNullable(dados.get(id));
    }
}
