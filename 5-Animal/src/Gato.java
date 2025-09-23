class Gato extends Mamifero {
    String cor;

    Gato(String nome, int idade, boolean temPelos, String cor) {
        super(nome, idade, temPelos);
        this.cor = cor;
    }

    void arranhar() {}

    @Override
    void emitirSom() {}

    @Override
    void mostrarDados() {
        super.mostrarDados();
        System.out.println(cor);
    }
}