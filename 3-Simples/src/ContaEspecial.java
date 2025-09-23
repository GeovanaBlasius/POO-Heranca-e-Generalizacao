class ContaEspecial extends Conta {
    int diasSemJuros;
    double limite;

    ContaEspecial(String banco, int agencia, int numeroconta, String nomecorrente, int diasSemJuros, double limite) {
        super(banco, agencia, numeroconta, nomecorrente);
        this.diasSemJuros = diasSemJuros;
        this.limite = limite;
    }

    void mostrarDados() {
        super.mostrarDados();
        System.out.println(diasSemJuros);
        System.out.println(limite);
    }
}