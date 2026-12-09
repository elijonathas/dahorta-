import java.math.BigDecimal;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * Desconto percentual: tira uma fracao do total. Ex.: 0.10 para 10 por cento.
 */
public class DescontoPercentual implements Desconto {

    private final BigDecimal percentual;

    public DescontoPercentual(BigDecimal percentual) {
        this.percentual = percentual;
    }

    @Override
    public BigDecimal aplicar(BigDecimal total) {
        return total.subtract(total.multiply(percentual));
    }
}
