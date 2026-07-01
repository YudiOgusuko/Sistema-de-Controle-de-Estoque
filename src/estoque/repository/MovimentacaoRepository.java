package estoque.repository;

import com.google.gson.reflect.TypeToken;
import estoque.enums.TipoMovimentacao;
import estoque.model.Movimentacao;
import estoque.util.ArquivoJson;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MovimentacaoRepository implements RepositoryMetodosMovimentacao<Movimentacao> {

    private final List<Movimentacao> movimentacaoList;

    public MovimentacaoRepository() {
        Type tipo = new TypeToken<List<Movimentacao>>(){}.getType();
        List<Movimentacao> carregados = ArquivoJson.carregar("src/estoque/dados/movimentacao.json", tipo);
        this.movimentacaoList = carregados != null ? carregados : new ArrayList<>();
    }

    @Override
    public void adicionar(Movimentacao movimentacao) {
        movimentacaoList.add(movimentacao);
    }

    @Override
    public List<Movimentacao> listarTodos() {
        List<Movimentacao> lista =  movimentacaoList;

        if(lista.isEmpty()) {
            System.out.println("Nenhuma Movimentação até o momento.");
        }

        return lista;
    }

    @Override
    public void salvar() {
        ArquivoJson.salvar(movimentacaoList, "src/estoque/dados/movimentacao.json");
    }

    @Override
    public List<Movimentacao> listarPorProduto(String codigo) {
        List<Movimentacao> lista = movimentacaoList.stream()
                .filter(c -> c.getCodigoProduto().equalsIgnoreCase(codigo))
                .toList();

        if(lista.isEmpty()) {
            System.out.println("Nenhuma Movimentação até o momento.");
        }

        return lista;
    }

    @Override
    public List<Movimentacao> listarPorTipo(TipoMovimentacao tipo) {
        List<Movimentacao> lista = movimentacaoList.stream()
                .filter(t -> t.getTipoMovimentacao().equals(tipo))
                .toList();

        if(lista.isEmpty()) {
            System.out.println("Nenhuma Movimentação até o momento.");
        }

        return lista;
    }
}
