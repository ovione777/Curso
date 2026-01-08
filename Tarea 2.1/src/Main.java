import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el nombre de la factura");
        String nombreFactura = scanner.nextLine();

        try {
            System.out.println("Ingrese el precio del primer producto");
            double primerProducto = scanner.nextDouble();
            System.out.println("Ingrese el precio del segundo producto");
            double segundoProducto = scanner.nextDouble();
            System.out.println(primerProducto);
            System.out.println(segundoProducto);
            double subtotal = primerProducto + segundoProducto;
            double impuesto = subtotal * 0.19;
            double total = subtotal + impuesto;
            System.out.println("nombre de la factura:" + nombreFactura + ", el monto total bruto es: "
                    + subtotal + ", el impuesto es: " + impuesto + ", el monto total es:" + total);
        } catch (InputMismatchException e) {
            System.out.println("Los datos de entrada son incorrectos");
        } catch (Exception e) {
            System.out.println("Error General");
        }
    }
}