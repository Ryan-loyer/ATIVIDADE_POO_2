package DESAFIO4;

public class Main {
    public static void main(String[] args) {
        CaixaDeSom caixa = new CaixaDeSom();
        Projetor projetor = new Projetor();
        SmartTV smartTV = new SmartTV();

        SalaDeMidia sala = new SalaDeMidia();

        sala.iniciarSessaoDeMusica(caixa, "Save Prayer - Duran Duran");
        sala.iniciarSessaoDeFilme(projetor, "De olhos bem fechados");
        sala.iniciarSessaoDeMusica(smartTV, "Bohemian Rhapsody");
        sala.iniciarSessaoDeFilme(smartTV, "Laranja Mecânica");
    }
}
