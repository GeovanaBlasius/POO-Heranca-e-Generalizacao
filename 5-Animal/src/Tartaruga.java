class Tartaruga extends Reptil {
    boolean temCasco;

    Tartaruga(String nome, int idade, boolean temEscamas, boolean temCasco) {
        super(nome, idade, temEscamas);
        this.temCasco = temCasco;
    }

    void esconderNoCasco() {}

    @Override
    void emitirSom() {}

    @Override
    void mostrarDados() {
        super.mostrarDados();
        System.out.println(temCasco);
    }
}