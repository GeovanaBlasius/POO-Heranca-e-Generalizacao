class Reptil extends Animal {
    boolean temEscamas;

    Reptil(String nome, int idade, boolean temEscamas) {
        super(nome, idade);
        this.temEscamas = temEscamas;
    }

    void botarOvos() {}

    @Override
    void mostrarDados() {
        super.mostrarDados();
        System.out.println(temEscamas);
    }
}