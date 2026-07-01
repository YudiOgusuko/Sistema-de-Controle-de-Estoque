package estoque.service;

import estoque.exception.CategoriaInvalidaException;
import estoque.exception.ProdutoJaCadastradoException;
import estoque.exception.ProdutoNaoEncontradoExcepton;
import estoque.model.Produto;
import estoque.repository.ProdutoRepository;

import java.util.Comparator;
import java.util.List;

public class ProdutoService {

    ProdutoRepository produtoRepository = new ProdutoRepository();

    public void cadastrarProduto(Produto produto) throws ProdutoJaCadastradoException{
        if(produtoRepository.listarTodos().stream()
                .anyMatch(c -> c.getCodigo().equalsIgnoreCase(produto.getCodigo()))) {
            throw new ProdutoJaCadastradoException("Produto ja cadastrado no Sistema.");
        }
        produtoRepository.adicionar(produto);
        produtoRepository.salvar();

        System.out.println("Produto Cadastrado com Sucesso.");
    }

    public Produto buscarPorCodigo(String codigo) throws ProdutoNaoEncontradoExcepton{
       return produtoRepository.buscarPorCodigo(codigo)
                .orElseThrow(() -> new ProdutoNaoEncontradoExcepton("Nenhum Produto foi encontrado."));

    }

    public List<Produto> listarTodos() {
        List<Produto> lista = produtoRepository.listarTodos().stream().sorted(Comparator.comparing(Produto::getNome)).toList();

        if(lista.isEmpty()) {
            System.out.println("Não há nenhum Produto no Sistema.");
        }

        return lista;
    }

    public List<Produto> listarComEstoqueBaixo() {
        List<Produto> lista =  produtoRepository.listarComEstoqueBaixo().stream().sorted(Comparator.comparing(Produto::getNome)).toList();

        if(lista.isEmpty()) {
            System.out.println("Não há nenhum Produto com o Estoque Baixo.");
        }

        return lista;
    }

    public List<Produto> buscarPorCategoria(String categoria) throws CategoriaInvalidaException {
        List<Produto> lista =  produtoRepository.listarTodos().stream()
                .filter(c -> c.getCategoria().equalsIgnoreCase(categoria))
                .toList();

        if(lista.isEmpty()) {
            throw new CategoriaInvalidaException("Nenhum Produto com a Categoria '"+categoria+"' foi encontrado !");
        }

        return lista;
    }

    public Produto buscarPorNome(String nome) {

       return produtoRepository.listarTodos().stream()
                .filter(n -> n.getNome().equalsIgnoreCase(nome))
               .findFirst()
               .orElseThrow(() -> new ProdutoNaoEncontradoExcepton("Nenhum Produto foi encontrado."));

    }
}
