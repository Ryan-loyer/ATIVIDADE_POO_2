package DESAFIO3;

abstract class Animal {
    String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    void comer() {
        System.out.println(nome + " está comendo.");
    }

    abstract void fazerSom();
}

