package estoque.exception;

public class ProdutoNaoEncontradoExcepton extends RuntimeException {
    public ProdutoNaoEncontradoExcepton(String message) {
        super(message);
    }
}
