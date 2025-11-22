import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays; 

public class TestingFiles {

    public static void printIntArray(int[] array){
        if (array == null) {
            System.out.println("[ERROR] El arreglo es nulo.");
            return;
        }
        System.out.print("[ ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    public static void main(String[] args) throws IOException {
        Files fileHandler = new Files();
        BufferedReader bufer = new BufferedReader(new InputStreamReader(System.in));
        
        String fileName;
        int[] numeros;
        int datoBuscar;
        int resultadoBusqueda;

        System.out.println("Escribe el nombre del archivo de números a leer (ej: numeros.txt): ");
        fileName = bufer.readLine();
        numeros = fileHandler.fileToIntArray(fileName);
        
        if (numeros == null || numeros.length == 0) {
            System.out.println("[ERROR] No se pudo leer el archivo o está vacío. Saliendo...");
            return;
        }

        System.out.println("\n Contenido del arreglo cargado:");
        printIntArray(numeros);

        System.out.println("\nEscribe el número que quieres buscar en el arreglo: ");
        try {
            String input = bufer.readLine();
            datoBuscar = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Entrada inválida. Debe ingresar un número entero. Saliendo...");
            return;
        }

        System.out.println("\n--- Ejecutando Búsqueda Binaria ---");
        resultadoBusqueda = BusquedaBinaria.BusquedaBinaria(numeros, datoBuscar);

        System.out.println("\n--- Resultado ---");
        if (resultadoBusqueda != -1) {
            System.out.println(" El número " + datoBuscar + " fue encontrado en la posición " + resultadoBusqueda + " del arreglo.");
            System.out.println("El índice (0-based) es: " + (resultadoBusqueda - 1));
        } else {
            System.out.println("❌ El número " + datoBuscar + " no se encuentra en el arreglo.");
        }
        
        // Si el arreglo fue ordenado, mostrar cómo quedó
        if (!Arrays.equals(fileHandler.fileToIntArray(fileName), numeros)) {
            System.out.println("\nEl arreglo (posiblemente ordenado) después de la búsqueda es:");
            printIntArray(numeros);
        }
        
        System.out.println("\n--------------------------------------");
    }

}