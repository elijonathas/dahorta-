import java.math.BigDecimal;
import java.util.List;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * A regra de negocio dos produtos, separada do HTTP e do banco.
 *
 * O servico depende de ProdutoRepositorio (a abstracao), recebida pelo
 * construtor. Ele nunca da new numa classe de banco: quem decide qual
 * implementacao usar e quem cria o servico (veja ServidorDaHorta).
 * Esse e o D do SOLID (DIP) na pratica.
 */
public class ProdutoServico {

    private final ProdutoRepositorio repositorio;

    public ProdutoServico(ProdutoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public List<Produto> listar() {
        return repositorio.listarTodos();
    }

    public Produto buscar(int id) {
        return repositorio.buscarPorId(id);
    }

    public Produto criar(Produto p) {
        validar(p);
        return repositorio.inserir(p);
    }

    public boolean atualizar(Produto p) {
        validar(p);
        return repositorio.atualizar(p);
    }

    public boolean remover(int id) {
        return repositorio.remover(id);
    }

    private void validar(Produto p) {
        if (p.getNome() == null || p.getNome().isBlank()) {
            throw new ValidacaoException("o nome do prato e obrigatorio");
        }
        if (p.getPreco() == null || p.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidacaoException("o preco deve ser maior que zero");
        }
        if (p.getCategoriaId() <= 0) {
            throw new ValidacaoException("a categoria do prato e obrigatoria");
        }
    }
}
