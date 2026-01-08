import java.util.Scanner;

public class Tarea3 {
    public static void main(String[] args) {
        String nombreUno = "";
        String nombreDos = "";
        String nombreTres = "";
        String conversionUno = "";
        String conversionDos = "";
        String conversionTres = "";
        String resultadoFinal = "";
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.println("Ingrese el nompre del primer familiar");
            nombreUno = scanner.nextLine();
            System.out.println("Ingrese el nompre del segundo familiar");
            nombreDos = scanner.nextLine();
            System.out.println("Ingrese el nompre del tercer familiar");
            nombreTres = scanner.nextLine();
            conversionUno = nombreUno.substring(1,2).toUpperCase();
            conversionUno = conversionUno.concat(".");
            conversionUno = conversionUno.concat(nombreUno.substring(nombreUno.length()-2));
            conversionDos = nombreDos.substring(1,2).toUpperCase();
            conversionDos = conversionDos.concat(".");
            conversionDos = conversionDos.concat(nombreDos.substring(nombreDos.length()-2));
            conversionTres = nombreTres.substring(1,2).toUpperCase();
            conversionTres = conversionTres.concat(".");
            conversionTres = conversionTres.concat(nombreTres.substring(nombreTres.length()-2));
            resultadoFinal = conversionUno;
            resultadoFinal = resultadoFinal.concat("_");
            resultadoFinal = resultadoFinal.concat(conversionDos);
            resultadoFinal = resultadoFinal.concat("_");
            resultadoFinal = resultadoFinal.concat(conversionTres);
            System.out.println(conversionUno);
            System.out.println(conversionDos);
            System.out.println(conversionTres);
            System.out.println(resultadoFinal);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
