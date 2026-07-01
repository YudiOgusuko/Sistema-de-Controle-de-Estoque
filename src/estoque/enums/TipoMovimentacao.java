package estoque.enums;

import com.google.gson.annotations.SerializedName;

import java.util.Scanner;

public enum TipoMovimentacao {

    @SerializedName("Entrada")
    ENTRADA("Entrada"),

    @SerializedName("Saída")
    SAIDA("Saída");

    private String tipo;

    TipoMovimentacao(String tipo) {
        this.tipo = tipo;
    }

    public TipoMovimentacao tipoMovimentacao(Scanner scanner, String tipo) {
        String tipoVerificado = tipo;
        while(true) {
            for(TipoMovimentacao tipoMovimentacao : values()) {
                if(tipoMovimentacao.getTipo().equalsIgnoreCase(tipoVerificado)){
                    return tipoMovimentacao;
                }
            }
            System.out.println("Tipo Inválido.");
            System.out.println("Tipo de Movimetação: ");
            tipoVerificado = scanner.toString();
        }
    }


    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return tipo;
    }
}
