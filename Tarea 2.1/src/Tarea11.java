import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.chrono.ChronoLocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;

public class Tarea11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String fechaNacimiento = "";
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        LocalDate fechaNacimientoToDate;
        LocalDate fechaActual = LocalDate.now();
       try{

            System.out.println("Ingrese la fecha de nacimiento en el siguiente formato: yyyy-mm-dd");
            fechaNacimiento = scanner.next();
            fechaNacimientoToDate = LocalDate.parse(fechaNacimiento, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            System.out.println("La fecha de nacimiento es:" + fechaNacimientoToDate);
           Period periodo = Period.between(fechaNacimientoToDate,fechaActual);
           System.out.println("la edad es:"  + periodo.getYears() + " años con " + periodo.getMonths() + " meses y " +  periodo.getDays() + " dias.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
