package br.com.prada;

public class Tag {

    private final String nome;
    private final String formatada;

    public Tag(String nome, String formatada) {
        this.nome = nome;
        this.formatada = formatada;
    }

    public String getNome() {
        return nome;
    }

    public String getFormatada() {
        return formatada;
    }
}
