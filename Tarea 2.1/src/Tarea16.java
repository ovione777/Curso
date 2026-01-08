import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Tarea16 {
    public static void main(String[] args) {
        int[] a = new int[10];
        Scanner scanner = new Scanner(System.in);
        int maxocurrencia = 0;
        int elemento = 0;
        for (int i = 0; i < a.length; i++) {
            System.out.println("Ingresa numero");
            a[i] = scanner.nextInt();
        }
        for (int i = 0; i < a.length; i++){
            int contador = 0;
            for(int j=0; j < a.length; j++){
                if (a[i] == a[j]){
                    contador++;
                }
            }
            if(contador > maxocurrencia){
                maxocurrencia = contador;
                elemento = a[i];
            }

        }
        System.out.println("El elemento:" + elemento + ", tiene: " + maxocurrencia + " ocurrencia");
    }
}
