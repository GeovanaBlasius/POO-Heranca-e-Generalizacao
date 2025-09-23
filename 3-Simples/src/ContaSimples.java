class ContaSimples extends Conta {
    double saldoPoupanca;

    ContaSimples(String banco, int agencia, int numeroconta, String nomecorrente, double saldoPoupanca) {
        super(banco, agencia, numeroconta, nomecorrente);
        this.saldoPoupanca = saldoPoupanca;
    }

    boolean depositoPoupanca(double valor) {
        saldoPoupanca += valor;
        return true;
    }

    boolean saquePoupanca(double valor) {
        if (valor <= saldoPoupanca) {
            saldoPoupanca -= valor;
            return true;
        }
        return false;
    }

    void mostrarDados() {
        super.mostrarDados();
        System.out.println(saldoPoupanca);
    }
}