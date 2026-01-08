import java.util.function.Function;
import java.util.Arrays;

public class Tarea33 {
    public static void main(String[] args) {
        int[] arreglo = {12, 45, 3, 67, 89, 23, 90, 34};

        Function<int[], Integer> obtenerMayor = arr ->
                Arrays.stream(arr)
                        .reduce(Integer.MIN_VALUE, Math::max);

        int mayor = obtenerMayor.apply(arreglo);
        System.out.println("El número mayor es: " + mayor); // 90
    }
}

