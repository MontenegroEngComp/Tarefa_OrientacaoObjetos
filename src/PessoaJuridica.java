public class PessoaJuridica extends Pessoa {

    private String cnpj;
    private String razaoSocial;

    public PessoaJuridica(String nome, String email, String cnpj, String razaoSocial) {
        super(nome, email);
        this.cnpj = cnpj;
        this.razaoSocial = razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    @Override
    public String getDocumento() {
        return "CNPJ " + cnpj;
    }

    @Override
    public String toString() {
        return "Pessoa jurídica\n" + super.toString() + "\nRazão social: " + razaoSocial;
    }
}
