package DESAFIO4;

class Projetor implements ReprodutorVideo {
    @Override
    public void tocarVideo(String filme) {
        System.out.println("Exibindo vídeo: " + filme);
    }
}

