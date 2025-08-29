package questaotres;

import java.util.Arrays;


public class QuestaoTres {

	public static void main(String[] args) {
		Desconto d1 = new Desconto(1L,11.56);
        Desconto d2 = new Desconto(2L,54.22);
        Desconto d3 = new Desconto(3L,12.88);
        Desconto d4 = new Desconto(4L,59.54);
        Desconto d5 = new Desconto(5L,150.55);
        Desconto d6 = new Desconto(6L,56.63);

        Desconto d7 = new Desconto(7L,46.89);
        Desconto d8 = new Desconto(8L,455.53);
        Desconto d9 = new Desconto(9L,78.99);
        Desconto d10 = new Desconto(10L,78.67);
        Desconto d11 = new Desconto(11L,45.23);

        Desconto d12 = new Desconto(12L,937.29); 
        Desconto d13 = new Desconto(13L,899.22);
        Desconto d14 = new Desconto(14L,789.67);
        Desconto d15 = new Desconto(15L,899.66);

        Desconto d16 = new Desconto(16L,860.57);
        Desconto d17 = new Desconto(17L,46.22);
        Desconto d18 = new Desconto(18L,68.88);

        Desconto d19 = new Desconto(19L,15.27);
        Desconto d20 = new Desconto(20L,88.55);

        Funcionario f1 = new Funcionario(81L,"Jonas Alberto Lekinihs",3235.00);
        f1.setDescontos(Arrays.asList(d1, d2, d3, d4, d5, d6));

        Funcionario f2 = new Funcionario(82L,"Roseli Nunes",1750.22);
        f2.setDescontos(Arrays.asList(d7, d8, d9, d10, d11));

        Funcionario f3 = new Funcionario(83L,"Silvio Santos",17321.55);
        f3.setDescontos(Arrays.asList(d12, d13, d14, d15));

        Funcionario f4 = new Funcionario(84L, "Maria da Glória",7322.00);
        f4.setDescontos(Arrays.asList(d16, d17, d18));

        Funcionario f5 = new Funcionario(85L, "Roberto Robertinho",2280.66);
        f5.setDescontos(Arrays.asList(d19, d20));

        
        SalarioController controller = new SalarioController();
        controller.addFuncionario(f1);
        controller.addFuncionario(f2);
        controller.addFuncionario(f3);
        controller.addFuncionario(f4);
        controller.addFuncionario(f5);

        
        controller.calcularSalarioLiquido();
    }

}
