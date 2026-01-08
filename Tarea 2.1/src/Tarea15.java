import java.util.Scanner;

public class Tarea15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            int[] a = new int[7];
            int[] b = new int[3];
            int[] c = new int[3];
            for (int i = 0; i < a.length; i++) {
                System.out.println("Ingresa numero");
                a[i] = scanner.nextInt();
            }
            for(int i = 0; i < a.length; i++){
                if(a[i] < 0){
                   b[0] = b[0] + a[i];
                   c[0]++;
                }else if (a[i]==0){
                    c[1]++;
                }else{
                    b[2] += a[i];
                    c[2]++;
                }
            }
            if(c[2] ==0){
                c[2] = 1;
            }
            if(c[0] ==0){
                c[0] = 1;
            }
            double promedioPostivo = b[2] / c[2];
            double promedioNegativo = b[0] / c[0];
            System.out.println("promedio positivo: " + promedioPostivo );
            System.out.println("promedio negativo: " + promedioNegativo );
            System.out.println("contador cero:" + c[1]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
