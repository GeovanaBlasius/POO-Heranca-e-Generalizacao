class PessoaJuridica extends Pessoa {
    private String CNPJ;

    public PessoaJuridica(String nome) {
        super(nome);
    }

    public String getCNPJ() {
        return CNPJ;
    }

    public void setCNPJ(String CNPJ) {
        if (CNPJ.length() > 10) {
            this.CNPJ = CNPJ;
        }
    }

    @Override
    public String toString() {
        return "PessoaJuridica{" + "nome='" + getNome() + "', CNPJ='" + CNPJ + "'}";
    }
}