package ejercicios2_5;

import java.util.Scanner;

public class ejercicio_13 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner teclado = new Scanner(System.in);
	        double sumaAcreedores = 0;

	        while (true) {
	            System.out.print("Número de cuenta (negativo para salir): ");
	            int cuenta = teclado.nextInt();

	            if (cuenta < 0) break;

	            System.out.print("Saldo actual: ");
	            double saldo = teclado.nextDouble();

	            if (saldo > 0) {
	                System.out.println("Cuenta " + cuenta + " → Acreedor");
	                sumaAcreedores += saldo;
	            } else if (saldo < 0) {
	                System.out.println("Cuenta " + cuenta + " → Deudor");
	            } else {
	                System.out.println("Cuenta " + cuenta + " → Nulo");
	            }

	            System.out.println();
	        }

	        System.out.println("Suma total de saldos acreedores: " + sumaAcreedores);
	    }
	}
	}

}
