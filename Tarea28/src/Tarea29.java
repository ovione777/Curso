import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Tarea29 {
    public static void main(String[] args) {
       // String texto = "hola hola hola, adios adios";
       // Map<String, Integer> map = new HashMap<>();
        BiConsumer < String, Map <String,Integer>> consumer = (texto,frecuencia) -> {
            texto = texto.replaceAll("[\\p{Punct}¿¡]", "").toLowerCase();

            // Separar palabras
            String[] palabras = texto.split("\\s+");

            // Contar frecuencia
            for (String palabra : palabras) {
                frecuencia.merge(palabra, 1, Integer::sum);
            }
            System.out.println("frecuencia = " + Collections.max(frecuencia.entrySet(), Map.Entry.comparingByValue()).getKey() +
                    Collections.max(frecuencia.entrySet(), Map.Entry.comparingByValue()).getValue());
        };
        consumer.accept("hola, hola, hola, adios adios", new HashMap<>());
        // Encontrar la palabra con mayor frecuencia



    }
}
