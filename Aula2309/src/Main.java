public class Main {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Rodrigo");
        System.out.println(p);

        PessoaFisica pf = new PessoaFisica("Rodrigo");
        pf.setCPF("111.222.333-98");
        System.out.println(pf);

        PessoaJuridica pj = new PessoaJuridica("Empresa 0000");
        pj.setCNPJ("12.345.678/0001-90");
        System.out.println(pj);
    }
}