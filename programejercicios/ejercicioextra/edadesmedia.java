package ejercicioextra;

		import java.util.Random;
		import java.util.Scanner;

		public class edadesmedia {

		    public static void main(String[] args) {
		        Scanner teclado = new Scanner(System.in);
		        int opcion;

		        do {
		            System.out.println("\n===== MENÚ DE EJERCICIOS DE ARRAYS =====");
		            System.out.println("1. Edades de alumnos y cálculo de media");
		            System.out.println("2. Suma de posiciones pares y producto de impares");
		            System.out.println("3. Frecuencias de números entre 1 y 9");
		            System.out.println("0. Salir");
		            System.out.print("Elige una opción: ");
		            opcion = sc.nextInt();

		            switch (opcion) {
		                case 1 -> ejercicio1(sc);
		                case 2 -> ejercicio2();
		                case 3 -> ejercicio3();
		                case 0 -> System.out.println("Saliendo del programa...");
		                default -> System.out.println("Opción no válida. Intenta de nuevo.");
		            }
		        } while (opcion != 0);

		        sc.close();
		    }

		    // ============ EJERCICIO 1 ============
		    public static void ejercicio1(Scanner teclado) {
		        int[] edades = new int[20];
		        Random rand = new Random();

		        // Generar edades aleatorias entre 18 y 35
		        for (int i = 0; i < edades.length; i++) {
		            edades[i] = rand.nextInt(18, 36);
		        }

		        imprimirEdad(edades);
		    }

		    public static int leerEdad(Scanner teclado) {
		        int edad;
		        do {
		            System.out.print("Introduce edad (18-35): ");
		            edad = sc.nextInt();
		        } while (edad < 18 || edad > 35);
		        return edad;
		    }

		    public static double calcularMedia(int[] array) {
		        int suma = 0;
		        for (int edad : array) {
		            suma += edad;
		        }
		        return (double) suma / array.length;
		    }

		    public static void imprimirEdad(int[] array) {
		        System.out.println("\nEdades de los alumnos:");
		        for (int i = 0; i < array.length; i++) {
		            System.out.println("Alumno " + (i + 1) + ": " + array[i] + " años");
		        }
		        System.out.printf("Edad media: %.2f años%n", calcularMedia(array));
		    }

		    // ============ EJERCICIO 2 ============
		    public static void ejercicio2() {
		        int[] tabla = new int[20];
		        cargarTabla(tabla);

		        int sumaPares = sumaPares(tabla);
		        long prodImpares = prodImpares(tabla);

		        imprimirDatos(tabla, sumaPares, prodImpares);
		    }

		    public static int generarNumero() {
		        Random rand = new Random();
		        return rand.nextInt(1, 101);
		    }

		    public static void cargarTabla(int[] array) {
		        for (int i = 0; i < array.length; i++) {
		            array[i] = generarNumero();
		        }
		    }

		    public static int sumaPares(int[] array) {
		        int suma = 0;
		        for (int i = 0; i < array.length; i += 2) {
		            suma += array[i];
		        }
		        return suma;
		    }

		    public static long prodImpares(int[] array) {
		        long prod = 1;
		        for (int i = 1; i < array.length; i += 2) {
		            prod *= array[i];
		        }
		        return prod;
		    }

		    public static void imprimirDatos(int[] array, int suma, long producto) {
		        System.out.println("\nContenido del array:");
		        for (int i = 0; i < array.length; i++) {
		            System.out.printf("Posición %d -> %d%n", i, array[i]);
		        }
		        System.out.println("Suma de posiciones pares: " + suma);
		        System.out.println("Producto de posiciones impares: " + producto);
		    }

		    // ============ EJERCICIO 3 ============
		    public static void ejercicio3() {
		        int[] tabla = cargarTabla(20, 1, 9);
		        mostrarArray(tabla);
		        mostrarFrecuencias(tabla);
		    }

		    public static int[] cargarTabla(int tamaño, int valorMin, int valorMax) {
		        Random rand = new Random();
		        int[] array = new int[tamaño];
		        for (int i = 0; i < tamaño; i++) {
		            array[i] = rand.nextInt(valorMin, valorMax + 1);
		        }
		        return array;
		    }

		    public static void mostrarFrecuencias(int[] array) {
		        int[] frecuencia = new int[10]; // índice 0 no se usa
		        for (int valor : array) {
		            frecuencia[valor]++;
		        }

		        System.out.println("\nFrecuencia de números:");
		        for (int i = 1; i <= 9; i++) {
		            System.out.println("Cantidad de " + i + ": " + frecuencia[i]);
		        }
		    }

		    public static void mostrarArray(int[] array) {
		        System.out.print("\nContenido del array: ");
		        for (int valor : array) {
		            System.out.print(valor + " ");
		        }
		        System.out.println();
		    }
		}
	