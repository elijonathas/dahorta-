package com.dahorta.cap23_command;

public interface Comando {
    void executar();
    void desfazer();
    String descricao();
}
