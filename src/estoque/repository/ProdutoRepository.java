package estoque.repository;

import com.google.gson.reflect.TypeToken;
import estoque.model.Produto;
import estoque.util.ArquivoJson;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ProdutoRepository implements RepositoryMetodosProdutos<Produto> {

    private final List<Produto> produtoList;

    public ProdutoRepository() {
        Type tipo = new TypeToken<List<Produto>>(){}.getType();
        List<Produto> carregados = ArquivoJson.carregar("src/estoque/dados/produtos.json", tipo);
        this.produtoList = carregados != null ? carregados: new ArrayList<>();
    }

    @Override
    public void adicionar(Produto produto) {
        produtoList.add(produto);
    }

    @Override
    public Optional<Produto> buscarPorCodigo(String codigo) {
        return produtoList.stream()
                .filter(c -> c.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }

    @Override
    public void atualizar(Produto produto) {
        produtoList.removeIf(p -> p.getCodigo().equalsIgnoreCase(produto.getCodigo()));
        produtoList.add(produto);
        salvar();
    }

    @Override
    public void salvar() {
        ArquivoJson.salvar(produtoList, "src/estoque/dados/produtos.json");
    }

    @Override
    public List<Produto> listarTodos() {
        return Collections.unmodifiableList(produtoList);
    }

    @Override
    public List<Produto> listarComEstoqueBaixo() {
        return produtoList.stream()
                .filter(e -> e.getQuantidadeEmEstoque() < e.getEstoqueMinimo())
                .toList();
    }
}
