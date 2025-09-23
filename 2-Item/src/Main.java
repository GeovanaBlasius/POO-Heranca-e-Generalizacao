public class Main {
    public static void main(String[] args) {

        Livro livro = new Livro(1, "Java POO", "Geovana");
        CD cd = new CD(2, "Música Feliz", "Sony Music", 45.0f, 12, "Artista X", "Álbum Y");
        VHS vhs = new VHS(3, "Filme Terror", "Warner", 120.0f, "O Grande Filme");

        System.out.println(livro);
        System.out.println(cd);
        System.out.println(vhs);
    }
}