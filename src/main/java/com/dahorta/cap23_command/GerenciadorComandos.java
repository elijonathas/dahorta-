package com.dahorta.cap23_command;

import java.util.ArrayDeque;
import java.util.Deque;

public class GerenciadorComandos {
    private final Deque<Comando> historico = new ArrayDeque<>();

    public void executar(Comando comando) {
        comando.executar();
        historico.push(comando);
        System.out.println("[LOG] Executado: " + comando.descricao());
    }

    public void desfazerUltimo() {
        if (historico.isEmpty()) {
            System.out.println("[LOG] Nada para desfazer.");
            return;
        }
        Comando ultimo = historico.pop();
        ultimo.desfazer();
        System.out.println("[LOG] Desfeito: " + ultimo.descricao());
    }
}
