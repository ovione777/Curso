import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class Tarea10 {
    public static void main(String[] args) {
        int opcionIndice = 0;


        // los Map (o mapas) los veremos mas adelante en el curso en profundidad
// pero son como un arreglo asociativo, asocia un nombre (o indice) a un valor
// también se les conoce como diccionarios para almacenar datos en base a un nombre.
        Map<String, Integer> opciones = new HashMap();
        opciones.put("Actualizar", 1);
        opciones.put("Eliminar", 2);
        opciones.put("Agregar", 3);
        opciones.put("Listar", 4);
        opciones.put("Salir", 5);

        Object[] opArreglo = opciones.keySet().toArray();

        Object opcion = JOptionPane.showInputDialog(null,
                "Seleccione un Opción",
                "Mantenedor de Productos",
                JOptionPane.INFORMATION_MESSAGE, null, opArreglo, opArreglo[0]);

        if (opcion == null) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una operación");
        } else {
            opcionIndice = opciones.get(opcion.toString());
            switch (opcionIndice) {
                case 1:
                    JOptionPane.showMessageDialog(null, "Usuario Actualizado");
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Usuario Eliminado");
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Usuario Agregado");
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Usuario listado");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Salir");
                    break;
            }

        }
    }
}
