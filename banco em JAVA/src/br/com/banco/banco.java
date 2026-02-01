package br.com.banco;

public class Banco {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Matheus Carvalho");

        Conta contaCorrente = new ContaCorrente(cliente);
        Conta contaPoupanca = new ContaPoupanca(cliente);

        contaCorrente.depositar(1000);
        contaCorrente.sacar(250);

        contaCorrente.imprimirExtrato();
        contaPoupanca.imprimirExtrato();
    }
}