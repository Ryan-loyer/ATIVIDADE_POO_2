package DESAFIO2;

public class Main {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();

        ProcessadorPagamento cartao = new CartaoCredito(500);
        ProcessadorPagamento pix = new Pix();
        ProcessadorPagamento boleto = new Boleto();

        checkout.finalizarCompra(cartao, 450);
        checkout.finalizarCompra(pix, 120);
        checkout.finalizarCompra(boleto, 70);
        checkout.finalizarCompra(cartao, 600); 
    }
}
