package DESAFIO1;

public class Circulo extends Forma{
        private Double raio;

        public Circulo(String nome,Double raio){
            super(nome);
            this.raio = raio;
        }

        @Override
        public double calcularArea(){
            return 3.14 * raio * raio;
        }

        @Override
        public double calcularPerimetro(){
            return 2 * 3.14 * raio;
        }
}
