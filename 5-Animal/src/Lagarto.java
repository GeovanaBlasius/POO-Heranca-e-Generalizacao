class Lagarto extends Reptil {
    String corDaPele;

    Lagarto(String nome, int idade, boolean temEscamas, String corDaPele) {
        super(nome, idade, temEscamas);
        this.corDaPele = corDaPele;
    }

    void Rastejar() {}

    @Override
    void emitirSom() {}

    @Override
    void mostrarDados() {
        super.mostrarDados();
        System.out.println(corDaPele);
    }
}