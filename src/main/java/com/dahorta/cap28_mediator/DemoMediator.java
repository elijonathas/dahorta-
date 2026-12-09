package com.dahorta.cap28_mediator;

public class DemoMediator {
    public static void main(String[] args) {
        CentralDePedidos central = new CentralDePedidos();
        Cozinha cozinha = new Cozinha();
        Motoboy motoboy = new Motoboy();
        Cliente cliente = new Cliente();

        central.registrar(cozinha, motoboy, cliente);

        cozinha.marcarPronto();
        motoboy.sairParaEntrega();
        motoboy.entregar();
    }
}
