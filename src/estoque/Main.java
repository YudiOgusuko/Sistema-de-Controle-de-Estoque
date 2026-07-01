package estoque;

import estoque.model.Produto;
import estoque.repository.MovimentacaoRepository;
import estoque.service.MovimentacaoService;
import estoque.service.ProdutoService;

import java.util.Scanner;

public class Main {
    static void main() {

        ProdutoService produtoService = new ProdutoService();
        MovimentacaoService movimentacaoService = new MovimentacaoService();
        MovimentacaoRepository movimentacaoRepository = new MovimentacaoRepository();

        Scanner scanner = new Scanner(System.in);

        System.out.println(" === SISTEMA DE CONTROLE DE ESTOQUE ===");

        boolean parar = false;

        while(!parar) {

            System.out.println("""
                1. Cadastrar produto
                2. Buscar produto
                3. Listar
                4. Registrar estoque
                5. Ver histórico de movimentações 
                6. Ver valor total em estoque
                7. Ver movimentações dos produtos
                0. Sair                       
                        """
            );

            int escolha = lerInt(scanner, "Sua Opção: ");
            linha();
            limparTela();

            switch (escolha) {

                case 1:
                    System.out.println("Informe os Dados do Produto >>>");

                    String codigoProduto = lerString(scanner, "Código do Produto: ");
                    String nomeProduto = lerString(scanner, "Nome do Produto: ");
                    String categoriaProduto = lerString(scanner, "Categoria: ");
                    double precoProduto = lerDouble(scanner, "Preço: R$");
                    int quantidadeProduto = lerInt(scanner, "Quantidade em Estoque: ");
                    int estoqueMinimo = lerInt(scanner, "Quantidade mínima de Estoque: ");

                    Produto produto = new Produto(codigoProduto, nomeProduto, categoriaProduto, precoProduto, quantidadeProduto, estoqueMinimo);

                    produtoService.cadastrarProduto(produto);
                    linha();
                    break;

                case 2:
                    System.out.println("Escolha a forma de busca >>>");
                    System.out.println("""
                        1. Código
                        2. Nome
                        3. Categoria 
                        """);

                    int formaDeBusca = lerInt(scanner, "Sua Opção: ");
                    linha2();

                    switch (formaDeBusca) {
                        case 1:
                            System.out.println("Informe o Código do Produto >>>");
                            String codigo = lerString(scanner, "Código: ");
                            System.out.println(produtoService.buscarPorCodigo(codigo));
                            linha();
                            break;
                        case 2:
                            System.out.println("Informe o Nome do Produto >>>");
                            String nome = lerString(scanner, "Nome: ");
                            System.out.println(produtoService.buscarPorNome(nome));
                            linha();
                            break;
                        case 3:
                            System.out.println("Categoria do Produto >>>");
                            String categoria = lerString(scanner, "Categoria: ");
                            produtoService.buscarPorCategoria(categoria).forEach(System.out::println);
                            linha();
                            break;
                        default:
                            System.out.println("Opção Inválida.");
                            linha2();
                            break;
                    }
                    break;

                case 3:
                    System.out.println("O que deseja Listar >>>");
                    System.out.println("""
                            1. Listar todos os produtos
                            2. Listar produtos com estoque baixo
                            3. Listar Movimentação de Estoque
                            """);

                    int opcao = lerInt(scanner, "Sua Opção: ");
                    linha2();

                    switch (opcao) {

                        case 1:
                            System.out.println("Lista de Todos os Produtos >>>");
                            produtoService.listarTodos().forEach(System.out::println);
                            linha();
                            break;

                        case 2:
                            System.out.println("Lista de Produtos com o Estoque Baixo >>>");
                            produtoService.listarComEstoqueBaixo().forEach(System.out::println);
                            linha();
                            break;

                        case 3:
                            System.out.println("Lista da Movimentação >>>");
                            movimentacaoRepository.listarTodos().forEach(System.out::println);
                            linha();
                            break;

                        default:
                            System.out.println("Opção Inválida.");
                            linha();
                            break;
                    }
                    break;

                case 4:
                    System.out.println("O que deseja Registrar >>>");
                    System.out.println("""
                            1. Entrada de Estoque
                            2. Saída de Estoque
                            """);

                    int registrarOque = lerInt(scanner, "Sua Opção: ");

                    switch (registrarOque) {

                        case 1:
                            System.out.println("Insira os Dados >>>");
                            String codigoParaEntrada = lerString(scanner, "Código do Produto: ");
                            int quantidadeDeEntrada = lerInt(scanner, "Quantidade: ");
                            String motivoDaEntrada = lerString(scanner, "Motivo: ");

                            movimentacaoService.registrarEntrada(codigoParaEntrada, quantidadeDeEntrada, motivoDaEntrada);
                            linha();
                            break;

                        case 2:
                            System.out.println("Insira os Dados >>>");
                            String codigoDaSaida = lerString(scanner, "Código do Produto: ");
                            int quantidadeDeSaida = lerInt(scanner, "Quantidade: ");
                            String motivoDaSaida = lerString(scanner, "Motivo: ");

                            movimentacaoService.registrarSaida(codigoDaSaida, quantidadeDeSaida, motivoDaSaida);
                            linha();
                            break;

                        default:
                            System.out.println("Opção Inválida.");
                            linha();
                            break;
                    }
                    break;

                case 5:
                    System.out.println("Informe o código do Produto >>>");
                    String codigo = lerString(scanner, "Código do Produto: ");

                    movimentacaoService.listarHistoricoDoProduto(codigo).forEach(System.out::println);
                    linha();
                    break;

                case 6:
                    movimentacaoService.calcularValorTotalEmEstoque();
                    linha();
                    break;

                case 7:
                    movimentacaoService.listarMovimentacoesDosProdutos();
                    linha();
                    break;

                case 0:
                    System.out.print("Ecerrando o Sistema. Por Favor aguarde");
                    for(int c=0; c<3; c++) {
                        try {
                            Thread.sleep(1200);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.print(".");
                    }

                    parar = true;
                    break;

                default:
                    System.out.println("Opção Inválida.");
                    break;

            }
        }
    }

    public static void linha() {
        System.out.println("-".repeat(50));
    }

    public static void linha2() {
        System.out.println("-".repeat(30));
    }

    public static void limparTela() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }
        } catch (Exception e) {
            System.out.println("\n".repeat(50));
        }
    }

    public static String validarEmail(Scanner scanner, String email) {
        String emailValidado = "";
        boolean ok = false;

        while(!ok) {
            String entrada = lerString(scanner, "E-mail: ");
            if(!entrada.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$")){
                System.out.println("E-mail Inválido. Tente Novamente.");
            } else {
                emailValidado = entrada;
                ok = true;
            }
        }
        return emailValidado;
    }

    public static String lerString(Scanner scanner, String txt) {
        String valor = "";
        boolean ok = false;
        while(!ok) {
            System.out.print(txt);
            valor = scanner.nextLine().strip();
            if(valor.trim().isEmpty()) {
                System.out.println("Esse campo é obrigatório.");
            } else {
                ok = true;
            }
        }
        return valor;
    }

    public static int lerInt(Scanner scanner, String txt) {
        int numero = 0;
        boolean ok = false;
        while(!ok) {
            System.out.print(txt);
            String entrada = scanner.nextLine().strip();
            if(entrada.trim().isEmpty()) {
                System.out.println("Esse campo é obrigatório.");
            }
            else if(entrada.matches(".*[a-zA-Z\\sÀ-ú].*")) {
                System.out.println("Por Favor, apenas números.");
            }
            else {
                try {
                    numero = Integer.parseInt(entrada);
                    ok = true;
                } catch (NumberFormatException e) {
                    System.out.println("Valor Inválido.");
                }
            }
        }
        return numero;
    }

    public static double lerDouble(Scanner scanner, String txt) {
        double numero = 0;
        boolean ok = false;
        while(!ok) {
            System.out.print(txt);
            String entrada = scanner.nextLine().strip();
            if(entrada.trim().isEmpty()) {
                System.out.println("Esse campo é obrigatório.");
            }
            else if(entrada.matches(".*[a-zA-Z\\sÀ-ú].*")) {
                System.out.println("Por Favor, apenas números.");
            }
            else {
                try {
                    numero = Double.parseDouble(entrada);
                    ok = true;
                } catch (NumberFormatException e) {
                    System.out.println("Valor Inválido.");
                }
            }
        }
        return numero;
    }
}
