import java.util.Scanner;

import static java.lang.Math.*;

public class Tarea12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Ingresa el radio del circulo");
            double radio = scanner.nextDouble();
            double circunferencia = Math.PI * pow(radio, 2);
            System.out.println("el Area de circulo es: " + circunferencia);
        } catch (Exception e) {

        }
    }
}
