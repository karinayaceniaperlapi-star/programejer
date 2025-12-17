package ejercicios2_5;

import java.util.Scanner;

public class ejercicio8 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);

        System.out.println("***************");
        System.out.println("  Calculadora  ");
        System.out.println("***************");

        System.out.print("Introduce número 1: ");
        double n1 = teclado.nextDouble();
        System.out.print("Introduce número 2: ");
        double n2 = teclado.nextDouble();

        System.out.println("""
                1. Suma
                2. Resta
                3. Producto
                4. División
                5. Salir
                """);

        System.out.print("Introduce la opción: ");
        int opcion = teclado.nextInt();

        switch (opcion) {
            case 1:
            	System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
            	break;
            case 2:
            	System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
            	break;            
            case 3:
            	System.out.println(n1 + " * " + n2 + " = " + (n1 * n2));
            	break;
            case 4:
            	    if (n2 != 0)
                    System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
            	     else 
                    System.out.println("No se puede dividir por cero");
            	    break;
            
            case 5:
            	System.out.println("Saliendo...");
            	break;
            default :
            	System.out.println("Opción no válida");
        }
        teclado.close();
    }

	}


