package ejercicios2_5;

import java.util.Scanner;

public class ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

        System.out.print("Total de preguntas: ");
        int total = teclado.nextInt();

        System.out.print("Preguntas correctas: ");
        int correctas = teclado.nextInt();

        double porcentaje = (correctas * 100.0) / total;

        System.out.println("Porcentaje: " + porcentaje + "%");

        if (porcentaje >= 90)
            System.out.println("Nivel máximo");
        else if (porcentaje >= 75)
            System.out.println("Nivel medio");
        else if (porcentaje >= 50)
            System.out.println("Nivel regular");
        else
            System.out.println("Fuera de nivel");
        teclado.close();
    }

	}


