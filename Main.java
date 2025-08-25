import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Takashibata", 3590.0));
        funcionarios.add(new Gerente("Jubileu", 5500.0));
        funcionarios.add(new Vendedor("JuJu do pix", 2540.0));
        funcionarios.add(new Funcionario("Jacinto", 3200.0));
        funcionarios.add(new Gerente("Abigail", 6500.0));

        System.out.println("Relatório de Pagamentos:");
        System.out.println("-------------------------");

        for (Funcionario f : funcionarios) {
            System.out.printf("Nome: %s, Pagamento Total: R$ %.2f\n", f.getNome(), f.calcularPagamento());
        }
    }
}