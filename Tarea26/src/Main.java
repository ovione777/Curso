import org.ovione.modelo.TipoVuelo;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<TipoVuelo> vuelo = new ArrayList<>();

        vuelo.add(new TipoVuelo("AAL 933",
                "New York",
                "Santiago",
                LocalDateTime.of(2021, 8, 29,17,39,0),
                62)) ;

        vuelo.add(new TipoVuelo("LAT 755",
                "Sao Paulo",
                "Santiago",
                LocalDateTime.of(2021, 8,31,16,45,0),
                47)) ;

        vuelo.add(new TipoVuelo("SKU 621",
                "Rio Janeiro",
                "Santiago",
                LocalDateTime.of(2021, 8, 30,16,0,0),
                52)) ;

        Collections.sort(vuelo,(a,b) -> a.getFechaLlegada().compareTo(b.getFechaLlegada()));
        System.out.println(vuelo.toString());
        System.out.println(vuelo.getLast().toString());
        Collections.sort (vuelo, (b,c) -> b.getCantidadPasajeros().compareTo(c.getCantidadPasajeros()));
        System.out.println(vuelo.getFirst());



    }
    }
