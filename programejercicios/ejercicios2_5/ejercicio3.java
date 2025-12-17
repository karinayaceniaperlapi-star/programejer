package ejercicios2_5;

import java.util.Scanner;

public class ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce tu nota (1-10): ");
        int nota = teclado.nextInt();

        if (nota >= 1 && nota <= 2)
            System.out.println("Necesita mejorar");
        else if (nota >= 3 && nota <= 4)
            System.out.println("Necesita afianzar");
        else if (nota == 5)
            System.out.println("Suficiente");
        else if (nota == 6)
            System.out.println("Bien");
        else if (nota >= 7 && nota <= 8)
            System.out.println("Muy bien");
        else if (nota >= 9 && nota <= 10)
            System.out.println("Perfecto");
        else
            System.out.println("Dato incorrecto");
        teclado.close();
    }

	}


