package ejercicioString2_6;

import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce el nombre completo: ");
        String texto = teclado.nextLine();

        String[] palabras = texto.split(" ");
        String siglas = "";

        for (String palabra : palabras) {
            siglas += palabra.charAt(0);
        }

        System.out.println("Siglas: " + siglas.toUpperCase());
    }

}
