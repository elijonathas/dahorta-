package com.dahorta.cap38_persistencia_orm;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Adaptador simulado usando MapeadorProduto (paraLinha / deLinha) sem exigir
 * servidor MySQL ativo durante demonstracoes locais.
 */
public class ProdutoRepositorioSimulado implements ProdutoRepositorio {
    private final Map<String, MapeadorProduto.LinhaProduto> tabelaProdutos = new ConcurrentHashMap<>();

    @Override
    public void salvar(Produto produto) {
        MapeadorProduto.LinhaProduto linha = MapeadorProduto.paraLinha(produto);
        tabelaProdutos.put(linha.id(), linha);
    }

    @Override
    public Optional<Produto> buscarPorId(String id) {
        MapeadorProduto.LinhaProduto linha = tabelaProdutos.get(id);
        if (linha == null) return Optional.empty();
        return Optional.of(MapeadorProduto.deLinha(linha.id(), linha.nome(), linha.preco()));
    }
}
