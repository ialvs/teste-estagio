package questoes;

import java.util.regex.Pattern;

public class QuestaoUm {
	
	public static int parseHexInt(String numeroHexadecimal){
        
		if(!stringValida(numeroHexadecimal)) {
			throw new IllegalArgumentException("Número hexadecimal inválido: " + numeroHexadecimal);
		}
		
		int decimal = 0;
	    int base = 16;
	        
	    for (int i = 0; i < numeroHexadecimal.length(); i++) {
	            
	        char c = numeroHexadecimal.charAt(i);
	        int valor;

	        if (c >= '0' && c <= '9') {
	        	valor = c - '0';
	            } else if (c >= 'A' && c <= 'F') {
	                valor = 10 + (c - 'A');
	            } else { // a–f
	                valor = 10 + (c - 'a');
	            }
	            
	            decimal = decimal * base + valor;
	        }

	        return decimal;
		
    }
	
	public static boolean stringValida(String numeroHexadecimal) {
		
		if (numeroHexadecimal == null) {
        	return false;
        }
		
		String regex = "^[0-9A-Fa-f]+$";
        
        return Pattern.matches(regex, numeroHexadecimal);
    }

	public static void main(String[] args) {
		System.out.println(parseHexInt("A"));
		System.out.println(parseHexInt("1F"));
		System.out.println(parseHexInt("0"));
		System.out.println(parseHexInt("45F"));
		System.out.println(parseHexInt("G"));
		System.out.println(parseHexInt("-5"));
		System.out.println(parseHexInt("   "));
		System.out.println(parseHexInt(null));

	}

}
