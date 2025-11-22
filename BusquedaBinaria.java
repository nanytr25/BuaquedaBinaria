import java.util.Arrays;

public class BusquedaBinaria {

    private static boolean estaOrdenado(int[] A) {
        // Recorre el arreglo hasta el penúltimo elemento.
        for (int i = 0; i < A.length - 1; i++) {
            // Si encuentra un elemento mayor que el siguiente, está desordenado.
            if (A[i] > A[i + 1]) {
                return false;
            }
        }
        return true; // Si nunca encuentra un desorden, el arreglo está ordenado.
    }

    public static int BusquedaBinaria(int [] A, int dato){

        if (!estaOrdenado(A)) {
            System.out.println("[INFO] Arreglo desordenado. Ordenando ahora...");
            Arrays.sort(A);
        } else {
            System.out.println("[INFO] Arreglo ya ordenado. Procediendo a buscar...");
        }

        int inicio,fin,mitad;
        inicio =0;
        fin = A.length - 1;
        
        while(inicio <= fin){
            mitad = (inicio + fin)/2;
            if(A[mitad] == dato){
                return mitad+1;
            }else if(A[mitad] < dato){
                inicio = mitad +1;
            }else{
                fin = mitad -1;
            }
        }
        
        return -1;
    }
}