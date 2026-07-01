package estoque.repository;

import estoque.enums.TipoMovimentacao;

import java.util.List;

public interface RepositoryMetodosMovimentacao<T> {

    void adicionar(T objeto);
    List<T> listarTodos();
    void salvar();

    default List<T> listarPorProduto(String produto) {
        return List.of();
    }
    default List<T> listarPorTipo(TipoMovimentacao tipo) {
        return List.of();
    }
}
