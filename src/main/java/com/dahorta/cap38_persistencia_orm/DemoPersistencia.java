package com.dahorta.cap38_persistencia_orm;

import java.math.BigDecimal;

public class DemoPersistencia {
    public static void main(String[] args) {
        ProdutoRepositorio repo = new ProdutoRepositorioSimulado();
        repo.salvar(new Produto("p-1", "Bowl Vegano", new BigDecimal("26.50")));
        repo.salvar(new Produto("p-2", "Suco Verde", new BigDecimal("11.50")));

        repo.buscarPorId("p-1").ifPresent(p -> System.out.println("Recuperado: " + p));
    }
}
