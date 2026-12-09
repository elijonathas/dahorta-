package com.dahorta.cap38_persistencia_orm;

import java.util.Optional;

public interface ProdutoRepositorio {
    void salvar(Produto produto);
    Optional<Produto> buscarPorId(String id);
}
