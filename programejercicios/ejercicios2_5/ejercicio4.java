package ejercicios2_5;

import java.util.Scanner;

public class ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

        System.out.print("Número 1: ");
        int n1 = teclado.nextInt();
        System.out.print("Número 2: ");
        int n2 = teclado.nextInt();
        System.out.print("Número 3: ");
        int n3 = teclado.nextInt();

        int mayor = n1;
        if (n2 > mayor) mayor = n2;
        if (n3 > mayor) mayor = n3;

        System.out.println("El mayor es: " + mayor);
        teclado.close();
    }

	}


