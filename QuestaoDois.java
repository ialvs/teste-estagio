package questoes;


public class QuestaoDois {
	
	public static int[] maiorSoma(int[] listaNumeros){
		
		if(listaNumeros.length < 2) {
			throw new IllegalArgumentException("Lista deve possuir mais de dois numeros");
		}
		
		int maior, segundoMaior;
		
		if(listaNumeros[0] > listaNumeros[1]) {
			maior = listaNumeros[0];
			segundoMaior = listaNumeros[1];
		} else {
			maior = listaNumeros[1];
			segundoMaior = listaNumeros[0];
		}
		
		for (int i = 2; i < listaNumeros.length; i++) {
			
			if(listaNumeros[i] > maior) {
				segundoMaior = maior;
				maior = listaNumeros[i];
			} else if (listaNumeros[i] > segundoMaior) {
				segundoMaior = listaNumeros[i];
			}
		}
		
		int[] maioresNumeros = {maior,segundoMaior};
		
		return maioresNumeros;
		
	}

	public static void main(String[] args) {
		int[] lista1 = {1,10,3,7,9};
		int[] teste1 = maiorSoma(lista1);
		int soma1 = teste1[0] + teste1[1];
		System.out.println(teste1[0] + " + " + teste1[1] + " = " + soma1);
		
		int[] lista2 = {-2,1,-1,0};
		int[] teste2 = maiorSoma(lista2);
		int soma2 = teste2[0] + teste2[1];
		System.out.println(teste2[0] + " + " + teste2[1] + " = " + soma2);
		
		int[] lista3 = {};
		int[] teste3 = maiorSoma(lista3);
		int soma3 = teste3[0] + teste3[1];
		System.out.println(teste3[0] + " + " + teste3[1] + " = " + soma3);
	}

}
