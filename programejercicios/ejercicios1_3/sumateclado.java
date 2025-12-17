package ejercicios1_3;

import java.util.Scanner;

public class sumateclado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner teclado = new Scanner(System.in);

	        System.out.print("Introduce el primer número: ");
	        int n1 = teclado.nextInt();

	        System.out.print("Introduce el segundo número: ");
	        int n2 = teclado.nextInt();

	        int suma = n1 + n2;
	        System.out.println("La suma es: " + suma);
	 teclado.close();   
	}

}
