
import java.util.stream.IntStream;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        double result = IntStream.rangeClosed(1, 100)
                .filter(n -> n % 10 != 0)
                .mapToDouble(n -> n / 2.0)
                .sum();
        System.out.println("Resultado: " + result);
    }

}
