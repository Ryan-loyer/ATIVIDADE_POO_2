package DESAFIO2;

public class Checkout {
     public void finalizarCompra(ProcessadorPagamento metodo, double valorTotal) {
        boolean sucesso = metodo.processar(valorTotal);
        if (sucesso) {
            System.out.println("Transação concluída com sucesso.");
        } else {
            System.out.println("Falha na transação. Pagamento não autorizado.");
        }
    }
}
