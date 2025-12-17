package ejercicioString2_6;

import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

        System.out.print("Primera cadena: ");
        String c1 = teclado.nextLine();

        System.out.print("Segunda cadena: ");
        String c2 = teclado.nextLine();

        if (c1.equals(c2))
            System.out.println("Las cadenas son iguales.");
        else
            System.out.println("Las cadenas son diferentes.");
    }

	}


