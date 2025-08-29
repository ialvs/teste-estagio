package questaotres;

import java.util.List;

public class Funcionario {
    private Long idFuncionario;
    private String nomeCliente;
    private Double salarioBruto;
    
    private List<Desconto> descontos;
    
    public Funcionario(Long idFuncionario, String nomeCliente, Double salarioBruto){
    	this.idFuncionario = idFuncionario;
    	this.nomeCliente = nomeCliente;
    	this.salarioBruto = salarioBruto;
    }

	public Long getIdFuncionario() {
		return idFuncionario;
	}

	public void setIdFuncionario(Long idFuncionario) {
		this.idFuncionario = idFuncionario;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public Double getSalarioBruto() {
		return salarioBruto;
	}

	public void setSalarioBruto(Double salarioBruto) {
		this.salarioBruto = salarioBruto;
	}

	public List<Desconto> getDescontos() {
		return descontos;
	}

	public void setDescontos(List<Desconto> descontos) {
		this.descontos = descontos;
	}
    
}