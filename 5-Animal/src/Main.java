public class Main {
    public static void main(String[] args) {
        Gato gato = new Gato("Mimi", 3, true, "Branco");
        Cao cao = new Cao("Rex", 5, true, "Labrador");
        Tartaruga tartaruga = new Tartaruga("Tuga", 10, true, true);
        Lagarto lagarto = new Lagarto("Turco", 2, true, "Verde");

        gato.mostrarDados();
        cao.mostrarDados();
        tartaruga.mostrarDados();
        lagarto.mostrarDados();
    }
}