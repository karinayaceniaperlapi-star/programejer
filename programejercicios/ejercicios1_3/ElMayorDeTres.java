package ejercicios1_3;

import java.util.Scanner;

public class ElMayorDeTres {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner teclado = new Scanner(System.in);

	        System.out.print("Introduce A: ");
	        int a = teclado.nextInt();

	        System.out.print("Introduce B: ");
	        int b = teclado.nextInt();

	        System.out.print("Introduce C: ");
	        int c = teclado.nextInt();

	        int mayor = a;
	        int menor = a;

	        if (b > mayor) mayor = b;
	        if (c > mayor) mayor = c;

	        if (b < menor) menor = b;
	        if (c < menor) menor = c;

	        System.out.println("El mayor es: " + mayor);
	        System.out.println("El menor es: " + menor);
	        teclado.close();
	    }
	}


