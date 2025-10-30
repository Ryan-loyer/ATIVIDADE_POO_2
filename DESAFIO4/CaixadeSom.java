package DESAFIO4;

class CaixaDeSom implements ReprodutorAudio {
    @Override
    public void tocarMusica(String faixa) {
        System.out.println("Tocando música: " + faixa);
    }
}
