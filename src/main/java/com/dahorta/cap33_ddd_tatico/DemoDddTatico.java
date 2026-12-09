package com.dahorta.cap33_ddd_tatico;

public class DemoDddTatico {
    public static void main(String[] args) {
        Dinheiro dezA = Dinheiro.de("10.00");
        Dinheiro dezB = Dinheiro.de("10.00");
        System.out.println("Value Object igualdade por valor: " + dezA.equals(dezB));

        Produto bowl = new Produto("prod-1", "Bowl Vegano", Dinheiro.de("24.00"));
        Produto suco = new Produto("prod-2", "Suco Verde", Dinheiro.de("12.00"));

        Pedido pedido = new Pedido("ped-42");
        pedido.adicionarItem(bowl, 1);
        pedido.adicionarItem(suco, 2);
        pedido.confirmar();

        PedidoRepositorio repo = new PedidoRepositorioMemoria();
        repo.salvar(pedido);

        Pedido recuperado = repo.porId("ped-42").orElseThrow();
        System.out.println("Pedido recuperado: " + recuperado);
        System.out.println("Total: " + recuperado.total());
    }
}
