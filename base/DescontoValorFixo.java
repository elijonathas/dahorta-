import java.math.BigDecimal;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * Desconto de valor fixo: tira um valor em reais do total, sem deixar
 * o resultado ficar negativo.
 */
public class DescontoValorFixo implements Desconto {

    private final BigDecimal valor;

    public DescontoValorFixo(BigDecimal valor) {
        this.valor = valor;
    }

    @Override
    public BigDecimal aplicar(BigDecimal total) {
        return total.subtract(valor).max(BigDecimal.ZERO);
    }
}
