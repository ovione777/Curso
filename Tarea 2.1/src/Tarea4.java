import java.util.Scanner;

public class Tarea4 {
    public static void main(String[] args) {
        int numeroUno = 0;
        int numeroDos = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el primer número");
        numeroUno = scanner.nextInt();
        System.out.println("Ingrese el segundo numero");
        numeroDos = scanner.nextInt();
        String numeroOrdenadapos = (numeroUno > numeroDos) ? numeroUno + ","  + numeroDos: numeroDos + "," + numeroUno;
        System.out.println("el orden de número es :" + numeroOrdenadapos);
    }
}
