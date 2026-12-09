package com.dahorta.cap22_observer;

import java.util.ArrayList;
import java.util.List;

public class PedidoObservavel {
    private final String id;
    private StatusPedido status;
    private final List<ObservadorPedido> observadores = new ArrayList<>();

    public PedidoObservavel(String id, StatusPedido statusInicial) {
        this.id = id;
        this.status = statusInicial;
    }

    public void adicionar(ObservadorPedido observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void remover(ObservadorPedido observador) {
        observadores.remove(observador);
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void mudarStatus(StatusPedido novoStatus) {
        this.status = novoStatus;
        for (ObservadorPedido obs : List.copyOf(observadores)) {
            try {
                obs.atualizar(id, novoStatus);
            } catch (RuntimeException ex) {
                System.err.println("Falha ao notificar observador: " + ex.getMessage());
            }
        }
    }
}
