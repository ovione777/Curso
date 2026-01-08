import javax.swing.*;

public class Tarea6 {
    public static void main(String[] args) {
        String primerNombre = JOptionPane.showInputDialog("¿Cuál es tu nombre?");
        String segundoNombre = JOptionPane.showInputDialog("¿Cuál es tu nombre?");
        String tercerNomnbre = JOptionPane.showInputDialog("¿Cuál es tu nombre?");
        String[] arregloPrimerNombre = primerNombre.split(" ");
        String[] arregloSegundoNombre = segundoNombre.split(" ");
        String[] arregloTercerNombre = tercerNomnbre.split(" ");
        int mayor = 0;
        if (arregloPrimerNombre[0].length() > arregloSegundoNombre[0].length()) {
            if ((arregloPrimerNombre[0].length() > arregloTercerNombre[0].length())){
                System.out.println("el nombre mas largo es:" +  primerNombre);
            }else{
                System.out.println("el nombre mas largo es:" +  tercerNomnbre);
            }
        }else if ((arregloSegundoNombre[0].length() > arregloTercerNombre[0].length())){
            System.out.println("el nombre mas largo es:" +  segundoNombre);
        }else{
            System.out.println("el nombre mas largo es:" +  tercerNomnbre);
        }
    }
}
