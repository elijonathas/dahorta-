package com.dahorta.cap28_mediator;

public class CentralDePedidos implements Mediador {
    private Cozinha cozinha;
    private Motoboy motoboy;
    private Cliente cliente;

    public void registrar(Cozinha cozinha, Motoboy motoboy, Cliente cliente) {
        this.cozinha = cozinha;
        this.motoboy = motoboy;
        this.cliente = cliente;
        this.cozinha.definirMediador(this);
        this.motoboy.definirMediador(this);
        this.cliente.definirMediador(this);
    }

    @Override
    public void notificar(Colega origem, String evento) {
        if ("PRONTO".equals(evento)) {
            if (motoboy != null) {
                motoboy.acionar();
            }
            if (cliente != null) {
                cliente.avisar("seu pedido esta pronto");
            }
        } else if ("A_CAMINHO".equals(evento)) {
            if (cliente != null) {
                cliente.avisar("o motoboy saiu para entrega");
            }
        } else if ("ENTREGUE".equals(evento)) {
            if (cliente != null) {
                cliente.avisar("pedido entregue, bom apetite");
            }
        }
    }
}
