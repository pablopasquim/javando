package org.example.contas;

public record Agencia(String nome, String numero, Integer qtd_clientes, String endereco) {
    @Override
    public String toString() {
        return "Agencia{ " + " " +
                nome + " " +
                numero +  " " +
                qtd_clientes + " " +
                endereco + " " +
                " }";
    }
}
