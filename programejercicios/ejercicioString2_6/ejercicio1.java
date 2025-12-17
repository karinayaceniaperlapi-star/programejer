package ejercicioString2_6;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner teclado = new Scanner(System.in);

	        System.out.print("Introduce un texto: ");
	        String texto = teclado.nextLine();

	        // Longitud del texto
	        System.out.println("Longitud: " + texto.length());

	        // Carácter en la posición 7 (recordar que empieza en 0)
	        if (texto.length() >= 8)
	            System.out.println("Carácter en posición 7: " + texto.charAt(7));
	        else
	            System.out.println("El texto es demasiado corto para tener un carácter en la posición 7.");

	        // Posición del primer 'x'
	        int pos = texto.indexOf('x');
	        if (pos != -1)
	            System.out.println("Primera aparición de 'x': posición " + pos);
	        else
	            System.out.println("Carácter no encontrado.");

	        // Texto en mayúsculas
	        System.out.println("Texto en mayúsculas: " + texto.toUpperCase());
	    }
	}
	

