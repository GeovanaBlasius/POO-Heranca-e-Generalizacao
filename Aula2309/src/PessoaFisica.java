class PessoaFisica extends Pessoa {
    private String CPF;

    public PessoaFisica(String nome) {
        super(nome);
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        if (CPF.length() > 10) {
            this.CPF = CPF;
        }
    }

    @Override
    public String toString() {
        return "PessoaFisica{" + "nome='" + getNome() + "', CPF='" + CPF + "'}";
    }
}