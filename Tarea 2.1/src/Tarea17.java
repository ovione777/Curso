import java.util.Scanner;

public class Tarea17 {
    public static void main(String[] args) {
        int[] a = new int[12];
        Scanner scanner = new Scanner(System.in);
        int total = 0;
        while (total < 12) {
            System.out.println("Ingrese un numero entre 1 y 6");
            a[total] = scanner.nextInt();
            if (a[total] >= 1 && a[total] <= 6) {
                total++;
            }
        }
        for (int i = 1; i <= 6; i++) {
            int contador = 0;
            System.out.print(i + ":");
            for (int j = 0; j < a.length; j++) {
                if (i == a[j]) {
                    contador++;
                    System.out.print("*");
                }

            }
            System.out.println("");

        }
    }
}
