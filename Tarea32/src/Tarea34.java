import java.util.Arrays;
import java.util.stream.Stream;

public class Tarea34
{
    public static void main(String[] args) {
        String[][] lenguajes = {
                {"java", "groovy"},
                {"php"},
                {"c#", "python", "groovy"},
                {"java", "javascript", "kotlin"},
                {"javascript"},
                {}
        };

        String[] resultado = Arrays.stream(lenguajes)       // Stream<String[]>
                .flatMap(Arrays::stream)                        // Stream<String>
                .distinct()                                     // elimina duplicados
                .toArray(String[]::new);                        // convierte a arreglo

        System.out.println(Arrays.toString(resultado));

    }
}
