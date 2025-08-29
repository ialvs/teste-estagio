package questaotres;

import java.util.ArrayList;
import java.util.List;

public class SalarioController {

    private List<Funcionario> funcionarios;

    public SalarioController() {
        this.funcionarios = new ArrayList<>();
    }

    public void addFuncionario(Funcionario funcionario) {
        this.funcionarios.add(funcionario);
    }

    public void calcularSalarioLiquido() {
    
        for (Funcionario funcionario : funcionarios) {
            double totalDescontos = 0.0;

            if (funcionario.getDescontos() != null) {
                for (Desconto desconto : funcionario.getDescontos()) {
                    totalDescontos += desconto.getValorDesconto();
                }
            }

            double salarioLiquido = funcionario.getSalarioBruto() - totalDescontos;

            System.out.println(funcionario.getNomeCliente() + " R$ " + salarioLiquido);
        }
    }
}

