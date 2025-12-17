package ejercicioString2_6;

import java.util.Scanner;

public class ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     Scanner teclado = new Scanner(System.in);

	        System.out.print("Introduce una oración: ");
	        String oracion = teclado.nextLine();

	        String[] palabras = oracion.split(" ");
	        System.out.println("Número de palabras: " + palabras.length);
	    }
	}



