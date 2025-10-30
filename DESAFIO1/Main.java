package DESAFIO1;

public class Main {
    public static void main(String[] args) {
        Retangulo retangulo = new Retangulo("Retangulo",5.0, 20.0);
        Circulo circulo = new Circulo("Circulo",3.0);

        retangulo.exibirNome();
        System.out.printf("Área: %.2f%n", retangulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n", retangulo.calcularPerimetro());
        System.out.println();

        circulo.exibirNome();
        System.out.printf("Área: %.2f%n", circulo.calcularArea());
        System.out.printf("Perímetro: %.2f%n", circulo.calcularPerimetro());
    }
}
