package com.dahorta.cap38_persistencia_orm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Adaptador JDBC com PreparedStatement parametrizado e try-with-resources.
 */
public class ProdutoRepositorioJdbc implements ProdutoRepositorio {
    private final Supplier<Connection> provedorConexao;

    public ProdutoRepositorioJdbc(Supplier<Connection> provedorConexao) {
        this.provedorConexao = provedorConexao;
    }

    @Override
    public void salvar(Produto produto) {
        MapeadorProduto.LinhaProduto linha = MapeadorProduto.paraLinha(produto);
        String sql = "INSERT INTO produtos (id, nome, preco) VALUES (?, ?, ?) " +
                     "ON DUPLICATE KEY UPDATE nome = VALUES(nome), preco = VALUES(preco)";
        try (Connection conn = provedorConexao.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, linha.id());
            stmt.setString(2, linha.nome());
            stmt.setBigDecimal(3, linha.preco());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao persistir produto via JDBC", e);
        }
    }

    @Override
    public Optional<Produto> buscarPorId(String id) {
        String sql = "SELECT id, nome, preco FROM produtos WHERE id = ?";
        try (Connection conn = provedorConexao.get();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(MapeadorProduto.deResultSet(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao consultar produto via JDBC", e);
        }
    }
}
