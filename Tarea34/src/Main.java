import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Producto> producto = new ArrayList<>();
        producto.add(new Producto(10d,5));
        producto.add(new Producto(14.4d,10));
        producto.add(new Producto(12.4d,4));
        producto.add(new Producto(12.4d,2));
        producto.add(new Producto(10.3d,1));
        double total = producto.stream()
                .mapToDouble(p-> p.getPrecio() * p.getCantidad())
                .sum();

        System.out.println("total = " + total);

    }
}