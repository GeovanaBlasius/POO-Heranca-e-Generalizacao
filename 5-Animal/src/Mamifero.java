class Mamifero extends Animal {

    boolean temPelos;

    Mamifero(String nome, int idade, boolean temPelos) {
        super(nome, idade);
        this.temPelos = temPelos;
    }

    void amamentar() {}

    @Override
    void mostrarDados() {
        super.mostrarDados();
        System.out.println(temPelos);
    }
}