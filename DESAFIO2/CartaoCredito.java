package DESAFIO2;

class CartaoCredito implements ProcessadorPagamento{
    private double limite;

    public CartaoCredito(double limite) {
        this.limite = limite;
    }

    @Override
    public boolean processar(double valor) {
        if (valor <= limite) {
            System.out.printf("Pagamento de R$ %.2f aprovado no Cartão de Crédito.%n", valor);
            return true;
        } else {
            return false;
        }
    }
}
