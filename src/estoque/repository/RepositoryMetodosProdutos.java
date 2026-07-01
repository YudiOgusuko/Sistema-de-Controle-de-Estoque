package estoque.repository;

import java.util.List;
import java.util.Optional;

public interface RepositoryMetodosProdutos<T> {

    void adicionar(T objeto);
    List<T> listarTodos();
    void salvar();

    default void atualizar(T objeto){}
    default Optional<T> buscarPorCodigo(String codigo){
        return Optional.empty();
    }
   default List<T> listarComEstoqueBaixo(){
        return List.of();
   }

}
