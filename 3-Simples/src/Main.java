public class Main {
    public static void main(String[] args) {
        ContaSimples simples = new ContaSimples("Banco A", 1111, 12345, "Geovana", 500.0);
        ContaEspecial especial = new ContaEspecial("Banco B", 2222, 54321, "Geovana", 30, 1000.0);

        simples.depositoPoupanca(100.0);
        simples.saquePoupanca(50.0);

        simples.mostrarDados();
        especial.mostrarDados();
    }
}