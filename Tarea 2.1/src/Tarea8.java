import java.util.Scanner;

public class Tarea8 {
    public static void main(String[] args) {
        double nota = 0;
        double sumaNotaUno = 0;
        double sumaNotaCuatro = 0;
        double sumaNotaCinco = 0;
        int contadorNotaUno = 0;
        int contadorNotaCuatro = 0;
        int contadorNotaCinco = 0;
        Scanner scanner = new Scanner(System.in);
        try{

            for (int i = 0; i < 20; i++) {
                System.out.println("Ingrese la nota");
                nota = scanner.nextDouble();
                if(nota <= 0){
                    System.out.println("Nota invalida");
                    return;
                }else if(nota > 0 && nota <= 1){
                        sumaNotaUno+=nota;
                    contadorNotaUno++;
                }else if (nota > 1 && nota < 5){
                    sumaNotaCuatro += nota;
                    contadorNotaCuatro++;
                }else if (nota >= 5 && nota <=7){
                    sumaNotaCinco+=nota;
                    contadorNotaCinco++;
                }else{
                    System.out.println("Nota invalida");
                    return;
                }
            }
            System.out.println("la cantidad de notas menores que 1 son:" + contadorNotaUno + " y el promedio es: " + Math.round ((sumaNotaUno / contadorNotaUno) * 100.0) / 100.0);
            System.out.println("la cantidad de notas menores que 5 son:" + contadorNotaCuatro + " y el promedio es: " + Math.round ((sumaNotaCuatro / contadorNotaCuatro) * 100.0) / 100.0);
            System.out.println("la cantidad de notas mayores o iguales que 5 son:" + contadorNotaCinco + " y el promedio es: " + Math.round ((sumaNotaCinco / contadorNotaCinco) * 100.0) / 100.0);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
