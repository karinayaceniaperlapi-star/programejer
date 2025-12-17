package ejercicios2_5;

import java.util.Scanner;

public class ejercicio_10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        int num = teclado.nextInt();

        System.out.println("Con FOR:");
        for (int i = 1; i <= 10; i++)
            System.out.println(num + " x " + i + " = " + (num * i));

        System.out.println("\nCon WHILE:");
        int i = 1;
        while (i <= 10) {
            System.out.println(num + " x " + i + " = " + (num * i));
            i++;
        }

        System.out.println("\nCon DO WHILE:");
        i = 1;
        do {
            System.out.println(num + " x " + i + " = " + (num * i));
            i++;
        } while (i <= 10);
    }

	}


