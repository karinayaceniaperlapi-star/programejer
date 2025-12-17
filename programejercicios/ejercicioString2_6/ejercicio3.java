package ejercicioString2_6;

import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner teclado = new Scanner(System.in);
	        System.out.print("Introduce un texto: ");
	        String texto = teclado.nextLine();

	        String invertido = "";
	        for (int i = texto.length() - 1; i >= 0; i--) {
	            invertido += texto.charAt(i);
	        }

	        System.out.println("Texto al revés: " + invertido);
	    }
	
	}


