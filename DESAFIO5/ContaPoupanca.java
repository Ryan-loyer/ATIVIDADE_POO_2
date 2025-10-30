package DESAFIO5;

class ContaPoupanca extends ContaBancaria {
    public ContaPoupanca(int numeroConta, double saldoInicial) {
        super(numeroConta, saldoInicial);
    }

    @Override
    public boolean sacar(double valor) {
        double total = valor + 1.0; 
        if (saldo >= total) {
            saldo -= total;
            adicionarAoHistorico("Saque: R$ " + valor + " (Taxa: R$1.00)");
            return true;
        } else {
            return false;
        }
    }
}