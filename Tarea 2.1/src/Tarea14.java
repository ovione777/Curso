import java.util.Scanner;

public class Tarea14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            int[] a = new int[10];
            int numeroMaximo = Integer.MIN_VALUE;
            for(int i = 0; i < a.length; i++){
                System.out.println("Ingresa numero");
                a[i] = scanner.nextInt();
            }
            for(int i = 0; i < a.length; i++){
               numeroMaximo = a[i] >  numeroMaximo ? a[i]: numeroMaximo;
            }
            System.out.println("numero maximo es:" + numeroMaximo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
