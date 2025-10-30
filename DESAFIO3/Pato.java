package DESAFIO3;

class Pato extends Animal implements Voador, Nadador {
    Pato(String nome) {
        super(nome);
    }

    void fazerSom() {
        System.out.println("Quack quack!");
    }

    public void voar() {
        System.out.println(nome + " está voando baixo.");
    }

    public void nadar() {
        System.out.println(nome + " está nadando no lago.");
    }
}
