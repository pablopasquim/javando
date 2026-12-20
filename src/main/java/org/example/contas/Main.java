package org.example.contas;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var ContaRaque = new ContaBancaria("000823", 200);
        System.out.println("Conta de Antonia Raqueline Nº: " + ContaRaque.getNumero() + " Saldo: "  + ContaRaque.getSaldo());

        Agencia Nubank = new Agencia("Nubank", "00234", 30000, "Rua Rui Barbosa");
        System.out.println(Nubank);
    }
}