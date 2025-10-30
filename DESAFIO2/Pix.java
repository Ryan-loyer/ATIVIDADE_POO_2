package DESAFIO2;

public class Pix implements ProcessadorPagamento {
    @Override
    public boolean processar(double valor) {
        System.out.printf("Pagamento de R$ %.2f via PIX recebido com sucesso.%n", valor);
        return true;
    }
}

// Classe Boleto implementa ProcessadorPagamento
class Boleto implements ProcessadorPagamento {
    @Override
    public boolean processar(double valor) {
        System.out.printf("Boleto de R$ %.2f gerado. Aguardando pagamento.%n", valor);
        return true;
    }
}
