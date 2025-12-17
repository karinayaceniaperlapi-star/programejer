package ejercicios1_3;

import java.util.Scanner;

public class CompararDosNumeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner teclado = new Scanner(System.in);
     
        System.out.print("Introduce el primer número: ");
        int n1 = teclado.nextInt();

        System.out.print("Introduce el segundo número: ");
        int n2 = teclado.nextInt();

        if (n1 > n2)
            System.out.println("El mayor es: " + n1);
        else
            System.out.println("El mayor es: " + n2);
        teclado.close();
	}

}
