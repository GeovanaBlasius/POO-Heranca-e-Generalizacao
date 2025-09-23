class Animal {
    String nome;
    int idade;

    Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    void emitirSom() {}
    void mover() {}
    void mostrarDados() {
        System.out.println(nome);
        System.out.println(idade);
    }
}