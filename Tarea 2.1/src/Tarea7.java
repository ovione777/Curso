import java.util.Scanner;

public class Tarea7 {
    public static void main(String[] args) {
        int min = 0;
        int valor = 0;

        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 10; i++) {
            System.out.println("Ingrese el numero");
            valor = scanner.nextInt();
            if (i == 0) {
                min = valor;
            } else if (valor < min) {
                min = valor;
            }

        }
        System.out.println("el valor menor es:" + min);
        String resultado = (min < 10) ? "el valor es menor a 10" : "el valor es igual o mayor que 10";
        System.out.println(resultado);

    }
}
