import java.util.Scanner;

public class Tarea5 {
    public static void main(String[] args) {
        int capacidadActual = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la capacidad actual del tanque");
        try {
            capacidadActual = scanner.nextInt();
            if(capacidadActual >= 70){
                System.out.println("Estanque lleno");
            }
            if(capacidadActual >= 60 && capacidadActual < 70){
                System.out.println("Estanque casi lleno");
            }
            if(capacidadActual >= 40 && capacidadActual < 60){
                System.out.println("Estanque 3/4");
            }
            if(capacidadActual >= 35 && capacidadActual < 40){
                System.out.println("medio estanque");
            }
            if(capacidadActual >= 20 && capacidadActual < 35){
                System.out.println("suficiente");
            }
            if(capacidadActual >= 1 && capacidadActual < 20){
                System.out.println("insuficiente");
            }
            if(capacidadActual < 1){
                System.out.println("tanque vacío");
            }

        } catch (Exception e) {
            System.out.println("problemas al procesar la operación ");
        }
    }
}
