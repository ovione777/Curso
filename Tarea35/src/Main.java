 import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
 import java.util.Scanner;

 //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fechaToString = "19860930";
        System.out.println("Ingrese la fecha, formato YYYYmmdd ");
        fechaToString = sc.next();

        // 33613500

        LocalDate fecha = LocalDate.parse(fechaToString,DateTimeFormatter.ofPattern("yyyyMMdd"));
        LocalDate fecha2 = LocalDate.now();
        Period periodo = Period.between(fecha,fecha2);
        System.out.println( periodo.getYears() + "Años, " + periodo.getMonths() + " Meses," + periodo.getDays() + " Días." ) ;
    }
}