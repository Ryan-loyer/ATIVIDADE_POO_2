package DESAFIO1;

public class Retangulo extends Forma {
        private Double largura,altura;

        public Retangulo(String nome,Double largura,Double altura){
            super(nome);
            this.altura = altura;
            this.largura = largura;
        }
        
         @Override
        public double calcularArea(){
            return largura * altura;
        }

        @Override
        public double calcularPerimetro(){
            return 2 * (largura + altura);
        }
}
