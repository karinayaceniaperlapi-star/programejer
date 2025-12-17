package ejercicios2_5;

import java.util.Scanner;

public class ejercicio_11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

        System.out.print("¿Cuántos números vas a ingresar? ");
        int n = teclado.nextInt();

        int pares = 0;
        int impares = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Introduce el número " + i + ": ");
            int num = teclado.nextInt();

            if (num % 2 == 0)
                pares++;
            else
                impares++;
        }

        System.out.println("Cantidad de números pares: " + pares);
        System.out.println("Cantidad de números impares: " + impares);
    }

	}


