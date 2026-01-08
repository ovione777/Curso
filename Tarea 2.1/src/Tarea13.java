import java.util.Scanner;

public class Tarea13 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            int[] a = new int[10];
            int[] b = new int[10];
            for(int i = 0; i < a.length; i++){
                 System.out.println("Ingresa numero");
                 a[i] = scanner.nextInt();
             }
             for(int i = 0; i < a.length; i++){
                 b[i] = a[a.length-1-i];
             }
             for (int i = 0; i < b.length; i++){
                 System.out.println("i->" + b[i]);
             }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
