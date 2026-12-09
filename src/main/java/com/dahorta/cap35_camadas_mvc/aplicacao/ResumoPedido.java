package com.dahorta.cap35_camadas_mvc.aplicacao;

import java.math.BigDecimal;

/**
 * Modelo de apresentacao (view model / DTO): expoe apenas os dados necessarios
 * para a resposta, sem vazar a estrutura interna do agregado Pedido.
 */
public record ResumoPedido(String id, BigDecimal total) {}
