import java.util.Scanner;

public class Tarea9 {
    public static void main(String[] args) {
        int numeroUno = 0;
        int numeroDos = 0;
        Scanner scanner = new Scanner(System.in);
        int numeroAbsoluto = 0;
        int numeroAbsolutoDos = 0;
        int multiplicacion = 0;
        try{
            System.out.println("Ingrese el primer número");
            numeroUno = scanner.nextInt();
            System.out.println("Ingrese el segundo numero");
            numeroDos = scanner.nextInt();
            numeroAbsoluto = Math.abs(numeroUno);
            numeroAbsolutoDos = Math.abs(numeroDos);
            if (numeroUno == 0 || numeroDos ==0   ){
                System.out.println("el valor de la multiplicación es 0");
                return;
            }
            for (int i = 0; i < numeroAbsolutoDos; i++) {
                multiplicacion += numeroAbsoluto;
            }
            if ((numeroUno < 0 && numeroDos > 0) || (numeroDos < 0 && numeroUno > 0)){
                System.out.println("el valor de la multiplicación es:-" + multiplicacion);
            }else{
                System.out.println("el valor de la multiplicación es:" + multiplicacion);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
