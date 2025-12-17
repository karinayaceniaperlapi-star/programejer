package ejercicios2_5;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

        System.out.print("Introduce tu sueldo: ");
        double sueldo = teclado.nextDouble();

        if (sueldo > 3000) {
            System.out.println("Debe abonar impuestos.");
        } else {
            System.out.println("No debe abonar impuestos.");
        }
        teclado.close();
    }

	}


