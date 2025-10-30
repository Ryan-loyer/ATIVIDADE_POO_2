package DESAFIO5;

import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(123, 0);
        ContaPoupanca cp = new ContaPoupanca(456, 0);

        List<ContaBancaria> contas = new ArrayList<>();
        contas.add(cc);
        contas.add(cp);

        for (ContaBancaria conta : contas) {
            conta.depositar(1000);
            System.out.println("Depósito realizado na conta " + conta.numeroConta);

            boolean saque1 = conta.sacar(300);
            System.out.println("Saque de R$300: " + (saque1 ? "Sucesso" : "Falha"));

            boolean saque2 = conta.sacar(900);
            System.out.println("Saque de R$900: " + (saque2 ? "Sucesso" : "Falha"));

            conta.imprimirHistorico();
        }
    }
}
