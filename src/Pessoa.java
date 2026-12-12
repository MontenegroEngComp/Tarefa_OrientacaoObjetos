// Classe abstrata: reúne o que é comum a toda pessoa e não pode ser instanciada diretamente.
public abstract class Pessoa {

    private String nome;
    private String email;

    public Pessoa(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Cada subclasse informa o seu documento: CPF ou CNPJ.
    public abstract String getDocumento();

    @Override
    public String toString() {
        return "Nome: " + nome + "\nE-mail: " + email + "\nDocumento: " + getDocumento();
    }
}
