/*
 * DaHorta : Capitulo 06 (SOLID)
 * Erro de regra de negocio: algum dado do produto e invalido.
 * O handler traduz esta excecao em uma resposta HTTP 400 (dado invalido).
 */
public class ValidacaoException extends RuntimeException {

    public ValidacaoException(String mensagem) {
        super(mensagem);
    }
}
