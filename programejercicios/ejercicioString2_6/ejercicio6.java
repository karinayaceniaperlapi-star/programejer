package ejercicioString2_6;

import java.util.Scanner;

public class ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce un texto: ");
        String texto = teclado.nextLine();

        // Quitar espacios y pasar a minúsculas
        texto = texto.replace(" ", "").toLowerCase();

        String invertido = new StringBuilder(texto).reverse().toString();

        if (texto.equals(invertido))
            System.out.println("Es un palíndromo.");
        else
            System.out.println("No es un palíndromo.");
    }

	}


