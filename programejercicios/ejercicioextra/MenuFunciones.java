package ejercicioextra;


		import java.util.Scanner;

		public class MenuFunciones {

		    // ======= MÉTODO 1: Pintar una línea =======
		    public static void pintar_linea(char caracter, int numero) {
		        for (int i = 0; i < numero; i++) {
		            System.out.print(caracter);
		        }
		        System.out.println(); // salto de línea al final
		    }

		    // ======= MÉTODO 2: Pasar a minúscula =======
		    public static String pasar_minuscula(String texto) {
		        return texto.toLowerCase();
		    }

		    // ======= MÉTODO 3: Pasar a mayúscula =======
		    public static String pasar_mayuscula(String texto) {
		        return texto.toUpperCase();
		    }

		    // ======= MÉTODO 4: Mostrar menú y manejar opciones =======
		    public static void menu() {
		        Scanner teclado= new Scanner(System.in);
		        int opcion;

		        do {
		            System.out.println("\n***********************");
		            System.out.println("        MENÚ");
		            System.out.println("***********************");
		            System.out.println("1. Pintar una línea");
		            System.out.println("2. Convertir letra a minúscula");
		            System.out.println("3. Convertir letra a mayúscula");
		            System.out.println("4. Convertir frase a minúscula");
		            System.out.println("5. Convertir frase a mayúscula");
		            System.out.println("6. Salir");
		            System.out.print("Elige una opción: ");

		            opcion = teclado.nextInt();
		            teclado.nextLine(); // limpiar el buffer

		            switch (opcion) {
		                case 1 -> {
		                    System.out.print("Introduce un carácter: ");
		                    char c = teclado.next().charAt(0);
		                    System.out.print("Introduce cuántas veces repetirlo: ");
		                    int n = teclado.nextInt();
		                    pintar_linea(c, n);
		                }
		                case 2 -> {
		                    System.out.print("Introduce una letra: ");
		                    String letra = teclado.nextLine();
		                    System.out.println("En minúscula: " + pasar_minuscula(letra));
		                }
		                case 3 -> {
		                    System.out.print("Introduce una letra: ");
		                    String letra = teclado.nextLine();
		                    System.out.println("En mayúscula: " + pasar_mayuscula(letra));
		                }
		                case 4 -> {
		                    System.out.print("Introduce una frase: ");
		                    String frase = teclado.nextLine();
		                    System.out.println("Frase en minúsculas: " + pasar_minuscula(frase));
		                }
		                case 5 -> {
		                    System.out.print("Introduce una frase: ");
		                    String frase = teclado.nextLine();
		                    System.out.println("Frase en mayúsculas: " + pasar_mayuscula(frase));
		                }
		                case 6 -> System.out.println("Saliendo del programa...");
		                default -> System.out.println("Opción no válida, intenta de nuevo.");
		            }

		        } while (opcion != 6);
		    }

		    // ======= MÉTODO PRINCIPAL =======
		    public static void main(String[] args) {
		        menu();
		    }
		}
	

