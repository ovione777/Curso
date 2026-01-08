import java.util.function.Consumer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
          //  String mensaje = "";
        //    mensaje = "Ian Alejandro Oviedo Perdomo, estudia en el liceo franco";

        Consumer<String> consumer = (mensaje) -> {
            System.out.println( mensaje.replaceAll("[\\s,.;]", ""));
        };
        consumer.accept("Ian Alejandro Oviedo Perdomo, estudia en el Liceo Franco");


        }

    }
