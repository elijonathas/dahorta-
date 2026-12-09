import java.math.BigDecimal;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * Um desconto que pode ser aplicado a um total.
 *
 * Esta interface e o exemplo do O do SOLID (OCP). Cada tipo de desconto do
 * DaHorta (percentual, valor fixo, frete gratis) e uma implementacao. Para
 * criar um novo tipo, escreve-se uma nova classe: o codigo que usa Desconto
 * nao precisa ser alterado. Aberto para extensao, fechado para modificacao.
 *
 * No Capitulo 21 (Strategy) este mesmo desenho ganha nome de padrao.
 */
public interface Desconto {

    BigDecimal aplicar(BigDecimal total);
}
