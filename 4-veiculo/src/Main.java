public class Main {
    public static void main(String[] args) {
        Caminhao caminhao = new Caminhao(true, 4);
        Carro carro = new Carro(true, 2);
        Moto moto = new Moto(true, 250);

        System.out.println(caminhao.motor);
        System.out.println(caminhao.eixos);

        System.out.println(carro.motor);
        System.out.println(carro.portas);

        System.out.println(moto.motor);
        System.out.println(moto.cilindradas);
    }
}