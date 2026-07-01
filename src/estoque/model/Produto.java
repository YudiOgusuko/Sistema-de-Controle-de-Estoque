package estoque.model;

public class Produto {

    private String codigo;
    private String nome;
    private String categoria;
    private double precoUnitario;
    private int quantidadeEmEstoque;
    private int estoqueMinimo;


    public Produto(String codigo, String nome, String categoria, double precoUnitario, int quantidadeEmEstoque, int estoqueMinimo) {
        this.codigo = codigo;
        this.nome = formatar(nome);
        this.categoria = formatar(categoria);
        this.precoUnitario = precoUnitario;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
        this.estoqueMinimo = estoqueMinimo;
    }

    public String getCodigo() {return codigo;}
    public String getNome() {return nome;}
    public String getCategoria() {return categoria;}
    public double getPrecoUnitario() {return precoUnitario;}
    public int getQuantidadeEmEstoque() {return quantidadeEmEstoque;}
    public int getEstoqueMinimo() {return estoqueMinimo;}

    public void setCodigo(String codigo) {this.codigo = codigo;}
    public void setNome(String nome) {this.nome = nome;}
    public void setCategoria(String categoria) {this.categoria = categoria;}
    public void setPrecoUnitario(double precoUnitario) {this.precoUnitario = precoUnitario;}
    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {this.quantidadeEmEstoque = quantidadeEmEstoque;}
    public void setEstoqueMinimo(int estoqueMinimo) {this.estoqueMinimo = estoqueMinimo;}

    public String formatar(String name) {

        name = name.replace("'", "").replace("\"", "");

        String[] palavra = name.toLowerCase().split("\\s+");
        StringBuilder formatada = new StringBuilder();

        for(String p : palavra){
            if(!p.isEmpty()){
                formatada.append(Character.toUpperCase(p.charAt(0)))
                        .append(p.substring(1))
                        .append(" ");
            }
        }
        return formatada.toString().trim();
    }

    @Override
    public String toString() {
        return String.format(
                "Codigo: %s | " +
                "Nome: %s | " +
                "Categoria: %s | " +
                "PrecoUnitario: %.2f | " +
                "Quantidade em Estoque: %d | " +
                "Estoque Mínimo: %d",
                codigo, nome, categoria, precoUnitario,
                quantidadeEmEstoque, estoqueMinimo
                );
    }
}
