package ejercicios2_5;

import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
        System.out.print("Introduce tu nota (1-10): ");
        int nota = teclado.nextInt();

        switch (nota) {
            case 1:
            case 2:
                System.out.println("Necesita mejorar");
                break;
            case 3:
            case 4:
                System.out.println("Necesita afianzar");
                break;
            case 5:
                System.out.println("Suficiente");
                break;
            case 6:
                System.out.println("Bien");
                break;
            case 7:
            case 8:
                System.out.println("Muy bien");
                break;
            case 9:
            case 10:
                System.out.println("Perfecto");
                break;
            default:
                System.out.println("Dato incorrecto");
        }
    

	        teclado.close();
	    }
	
	}

