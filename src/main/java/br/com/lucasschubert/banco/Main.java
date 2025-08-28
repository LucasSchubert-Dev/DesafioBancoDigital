package br.com.lucasschubert.banco;

public class Main {
    public static void main(String[] args) {
        Cliente lucas = new Cliente("Lucas Schubert", "123.456.789-00", "lucas@email.com");

        Conta cc = new ContaCorrente(lucas);
        Conta poupanca = new ContaPoupanca(lucas);

        Banco banco = new Banco("Banco Digital - Lucas");

        banco.adicionarConta(cc);
        banco.adicionarConta(poupanca);

        cc.depositar(1000.00);
        cc.transferir(300.00, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        // juros e tarifa para demonstrar comportamentos estendidos
        ((ContaPoupanca)poupanca).renderJuros();
        ((ContaCorrente)cc).cobrarTarifa();

        System.out.println("--- Após render juros e cobrar tarifa ---");
        banco.listarContas();

        // demonstrando empréstimo
        Emprestimo emp = new Emprestimo(lucas, 5000.00, 0.02, 12);
        System.out.printf("Total a pagar no empréstimo: R$%.2f%n", emp.calcularTotal());
    }
}
