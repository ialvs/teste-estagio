package questaotres;

public class Desconto {
	private Long idDesconto;
    private Double valorDesconto;

    private Funcionario funcionario;
    
    public Desconto(Long idDesconto, Double valorDesconto) {
    	this.idDesconto = idDesconto;
    	this.valorDesconto = valorDesconto;
    }

    public Long getIdDesconto() {
        return idDesconto;
    }
    public void setIdDesconto(Long idDesconto) {
        this.idDesconto = idDesconto;
    }

    public Double getValorDesconto() {
        return valorDesconto;
    }
    public void setValorDesconto(Double valorDesconto) {
        this.valorDesconto = valorDesconto;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }
    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
}
