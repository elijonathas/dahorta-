package com.dahorta.cap38_persistencia_orm;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Traducao explicita entre o modelo de objetos (Produto) e a linha relacional
 * da tabela `produtos` (id, nome, preco).
 */
public final class MapeadorProduto {
    public record LinhaProduto(String id, String nome, BigDecimal preco) {}

    private MapeadorProduto() {}

    public static LinhaProduto paraLinha(Produto produto) {
        return new LinhaProduto(produto.getId(), produto.getNome(), produto.getPreco());
    }

    public static Produto deLinha(String id, String nome, BigDecimal preco) {
        return new Produto(id, nome, preco);
    }

    public static Produto deResultSet(ResultSet rs) throws SQLException {
        return new Produto(
                rs.getString("id"),
                rs.getString("nome"),
                rs.getBigDecimal("preco")
        );
    }
}
