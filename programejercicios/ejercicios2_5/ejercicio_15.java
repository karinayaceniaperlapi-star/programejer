package ejercicios2_5;

import java.util.Scanner;

public class ejercicio_15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("*****************");
            System.out.println("   Calculadora   ");
            System.out.println("*****************");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Producto");
            System.out.println("4. División");
            System.out.println("5. Salir");
            System.out.print("Introduce la opción deseada: ");
            opcion = teclado.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Introduce el primer número: ");
                double n1 = teclado.nextDouble();
                System.out.print("Introduce el segundo número: ");
                double n2 = teclado.nextDouble();

                switch (opcion) {
                    case 1:
                        System.out.println("Operación seleccionada: Suma");
                        System.out.println(n1 + " + " + n2 + " = " + (n1 + n2));
                        break;
                    case 2:
                        System.out.println("Operación seleccionada: Resta");
                        System.out.println(n1 + " - " + n2 + " = " + (n1 - n2));
                        break;
                    case 3:
                        System.out.println("Operación seleccionada: Producto");
                        System.out.println(n1 + " * " + n2 + " = " + (n1 * n2));
                        break;
                    case 4:
                        System.out.println("Operación seleccionada: División");
                        if (n2 != 0)
                            System.out.println(n1 + " / " + n2 + " = " + (n1 / n2));
                        else
                            System.out.println("No se puede dividir por cero");
                        break;
                }
            } else if (opcion == 5) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opción " + opcion + " no disponible, vuelva a intentarlo.");
            }

            System.out.println(); // espacio entre ciclos
        } while (opcion != 5);
    }

	}


