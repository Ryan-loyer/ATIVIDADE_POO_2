package DESAFIO3;

class Pomba extends Animal implements Voador {
    Pomba(String nome) {
        super(nome);
    }

    void fazerSom() {
        System.out.println("Pruu pruu!");
    }

    public void voar() {
        System.out.println(nome + " está voando alto!");
    }
}
