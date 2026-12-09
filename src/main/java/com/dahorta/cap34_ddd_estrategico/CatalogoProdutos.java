package com.dahorta.cap34_ddd_estrategico;

import java.util.List;
import java.util.Optional;

/**
 * Porta do dominio do contexto de Pedidos/Comanda para consultar o catalogo.
 */
public interface CatalogoProdutos {
    Optional<Produto> buscarPorId(String id);
    List<Produto> listarTodos();
}
