package ejercicios2_5;

import java.util.Scanner;

public class ejercicio_14 {

	public static void main(String[] args) {
		// TODO Auto-generated method stubScanner sc = new Scanner(System.in);
		Scanner teclado = new Scanner(System.in);
        int mayores = 0, menores = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Introduce la nota " + i + ": ");
            int nota = teclado.nextInt();

            if (nota >= 7)
                mayores++;
            else
                menores++;
        }

        System.out.println("Notas mayores o iguales a 7: " + mayores);
        System.out.println("Notas menores a 7: " + menores);
    }
}