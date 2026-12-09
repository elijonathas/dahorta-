import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
 * DaHorta : Capitulo 06 (SOLID)
 * Uma implementacao de ProdutoRepositorio que guarda tudo na memoria.
 * Util para experimentar e testar sem precisar de banco nenhum.
 *
 * Ela honra o mesmo contrato da versao MySQL (mesmo comportamento esperado:
 * buscarPorId devolve null quando nao existe, etc.). E por isso que e
 * possivel trocar uma pela outra sem o resto do sistema perceber. Isso e o
 * L do SOLID (LSP): o subtipo e substituivel pelo tipo da abstracao.
 */
public class ProdutoRepositorioMemoria implements ProdutoRepositorio {

    private final Map<Integer, Produto> dados = new LinkedHashMap<>();
    private int proximoId = 1;

    @Override
    public List<Produto> listarTodos() {
        return new ArrayList<>(dados.values());
    }

    @Override
    public Produto buscarPorId(int id) {
        return dados.get(id);
    }

    @Override
    public Produto inserir(Produto p) {
        p.setId(proximoId++);
        dados.put(p.getId(), p);
        return p;
    }

    @Override
    public boolean atualizar(Produto p) {
        if (!dados.containsKey(p.getId())) {
            return false;
        }
        dados.put(p.getId(), p);
        return true;
    }

    @Override
    public boolean remover(int id) {
        return dados.remove(id) != null;
    }
}
