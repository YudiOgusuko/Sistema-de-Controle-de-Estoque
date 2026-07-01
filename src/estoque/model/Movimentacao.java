package estoque.model;

import estoque.enums.TipoMovimentacao;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Movimentacao {

    private String id;
    private String codigoProduto;
    private int quantidade;
    private TipoMovimentacao tipoMovimentacao;
    private LocalDateTime dataHora;
    private String motivo;

    public Movimentacao(String codigoProduto, int quantidade, TipoMovimentacao tipoMovimentacao, String motivo) {
        this.id = UUID.randomUUID().toString();
        this.codigoProduto = codigoProduto;
        this.quantidade = quantidade;
        this.tipoMovimentacao = tipoMovimentacao;
        this.dataHora = LocalDateTime.now();
        this.motivo = motivo;
    }

    public String getId() {return id;}
    public String getCodigoProduto() {return codigoProduto;}
    public int getQuantidade() {return quantidade;}
    public TipoMovimentacao getTipoMovimentacao() {return tipoMovimentacao;}
    public LocalDateTime getDataHora() {return dataHora;}
    public String getMotivo() {return motivo;}

    public void setId(String id) {this.id = id;}
    public void setCodigoProduto(String codigoProduto) {this.codigoProduto = codigoProduto;}
    public void setQuantidade(int quantidade) {this.quantidade = quantidade;}
    public void setTipoMovimentacao(TipoMovimentacao tipoMovimentacao) {this.tipoMovimentacao = tipoMovimentacao;}
    public void setDataHora(LocalDateTime dataHora) {this.dataHora = dataHora;}
    public void setMotivo(String motivo) {this.motivo = motivo;}

    @Override
    public String toString() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm");

        return String.format(
                "Id: %s | " +
                "Código do Produto: %s | " +
                "Quantidade: %d | " +
                "Tipo de Movimentação :%s | " +
                "Data e Hora: %s | " +
                "Motivo: %s",
                id, codigoProduto, quantidade, tipoMovimentacao,
                dataHora.format(formatter), motivo);
    }
}
