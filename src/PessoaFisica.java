import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PessoaFisica extends Pessoa {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private String cpf;
    private LocalDate dataNascimento;

    public PessoaFisica(String nome, String email, String cpf, LocalDate dataNascimento) {
        super(nome, email);
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String getDocumento() {
        return "CPF " + cpf;
    }

    @Override
    public String toString() {
        String data = dataNascimento == null ? "não informada" : dataNascimento.format(FORMATO_DATA);
        return "Pessoa física\n" + super.toString() + "\nData de nascimento: " + data;
    }
}
