package estoque.service;

import estoque.enums.TipoMovimentacao;
import estoque.exception.EstoqueInsuficienteException;
import estoque.exception.QuantidadeInvalidaException;
import estoque.model.Movimentacao;
import estoque.model.Produto;
import estoque.repository.MovimentacaoRepository;
import estoque.repository.ProdutoRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MovimentacaoService {

    ProdutoService produtoService = new ProdutoService();
    ProdutoRepository produtoRepository = new ProdutoRepository();
    MovimentacaoRepository movimentacaoRepository = new MovimentacaoRepository();

    public void registrarEntrada(String codigoProduto, int quantidade, String motivo) throws QuantidadeInvalidaException{
        Produto produto = produtoService.buscarPorCodigo(codigoProduto);

        if(quantidade <= 0) {
             throw new QuantidadeInvalidaException("Quantidade deve ser maior que 0.");
        }

        produto.setQuantidadeEmEstoque(produto.getQuantidadeEmEstoque() + quantidade);
        produtoRepository.atualizar(produto);
        produtoRepository.salvar();

        Movimentacao movimentacao = new Movimentacao(codigoProduto, quantidade, TipoMovimentacao.ENTRADA, motivo);
        movimentacaoRepository.adicionar(movimentacao);
        movimentacaoRepository.salvar();

        System.out.println("Entrada de Estoque Concluída.");
    }

    public void registrarSaida(String codigoProduto, int quantidade, String motivo) throws QuantidadeInvalidaException, EstoqueInsuficienteException{

        Produto produto = produtoService.buscarPorCodigo(codigoProduto);

        if(quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade deve ser maio que 0.");
        }

        if(quantidade > produto.getQuantidadeEmEstoque()) {
            throw new EstoqueInsuficienteException("Quantidade de Estoque Insuficiente.");
        }

        produto.setQuantidadeEmEstoque(produto.getQuantidadeEmEstoque() - quantidade);
        produtoRepository.atualizar(produto);
        produtoRepository.salvar();

        Movimentacao movimentacao = new Movimentacao(codigoProduto, quantidade, TipoMovimentacao.SAIDA, motivo);
        movimentacaoRepository.adicionar(movimentacao);
        movimentacaoRepository.salvar();

        System.out.println("Saída Realizada com Sucesso.");
    }

    public List<Movimentacao> listarHistoricoDoProduto(String codigo) {
        return movimentacaoRepository.listarPorProduto(codigo);
    }

    public void calcularValorTotalEmEstoque() {
        double totalEmEstoque = produtoRepository.listarTodos().stream()
                .mapToDouble(total -> total.getPrecoUnitario() * total.getQuantidadeEmEstoque()).sum();

        System.out.printf("O Valor Total em Estoque é de: R$%.2f%n", totalEmEstoque);
    }

    public void listarMovimentacoesDosProdutos() {

        Map<String, Long> movimentacoesDosProdutos = movimentacaoRepository.listarTodos()
                .stream()
                .collect(Collectors.groupingBy(Movimentacao::getCodigoProduto, Collectors.counting()));

        if(movimentacoesDosProdutos.isEmpty()) {
            System.out.println("Nenhuma movimentação até o momento.");
        }

        movimentacoesDosProdutos.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(p -> System.out.printf(
                  "Código do Produto: %s  |  Movimentações: %d%n",
                   p.getKey(), p.getValue()));
    }
}
