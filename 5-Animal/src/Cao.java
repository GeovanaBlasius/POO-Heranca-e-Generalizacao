class Cao extends Mamifero {
    String raca;

    Cao(String nome, int idade, boolean temPelos, String raca) {
        super(nome, idade, temPelos);
        this.raca = raca;
    }

    void abanarRabo() {}

    @Override
    void emitirSom() {}

    @Override
    void mostrarDados() {
        super.mostrarDados();
        System.out.println(raca);
    }
}