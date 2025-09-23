class Conta {

    String banco;
    int agencia;
    int numeroconta;
    String nomecorrente;

    Conta(String banco, int agencia, int numeroconta, String nomecorrente) {
        this.banco = banco;
        this.agencia = agencia;
        this.numeroconta = numeroconta;
        this.nomecorrente = nomecorrente;
    }

    boolean deposito(double valor) {
        return true;
    }

    boolean saque(double valor) {
        return true;
    }

    void mostrarDados() {
        System.out.println(banco);
        System.out.println(agencia);
        System.out.println(numeroconta);
        System.out.println(nomecorrente);
    }
}