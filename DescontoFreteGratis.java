import java.math.BigDecimal;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * Frete gratis: abate do total o valor da taxa de entrega.
 * Modela o tipo de desconto "frete" da regra RN5 do DaHorta.
 */
public class DescontoFreteGratis implements Desconto {

    private final BigDecimal frete;

    public DescontoFreteGratis(BigDecimal frete) {
        this.frete = frete;
    }

    @Override
    public BigDecimal aplicar(BigDecimal total) {
        return total.subtract(frete).max(BigDecimal.ZERO);
    }
}
