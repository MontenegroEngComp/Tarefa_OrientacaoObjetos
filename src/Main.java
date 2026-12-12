import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // A lista é do tipo Pessoa e aceita objetos das duas subclasses. Os dados são fictícios.
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(new PessoaFisica("Ana Souza", "ana@example.com", "000.000.000-00", LocalDate.of(1998, 5, 20)));
        pessoas.add(new PessoaJuridica("Café Central", "contato@example.com", "00.000.000/0000-00", "Café Central Ltda."));

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
            System.out.println();
        }
    }
}
