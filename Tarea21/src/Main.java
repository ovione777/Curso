//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
             Persona persona = new Persona("Sara", "Maldonado", "123456", "Mexico");
             System.out.println(persona);

             Cliente cliente = new Cliente("Carlos", "Oviedo", "0801198612345",
                                             "Colonia Villa los Laureles", 1005666);
             System.out.println(cliente);

             Empleado empleado = new Empleado("Mircia","Orellana","05021981022428",
                                             "los llanos",10000.00, 123);
             System.out.println(empleado);
             empleado.aumentarRemuneracion(10);

             Gerente gerente = new Gerente("Juan", "Perez", "1234567",
                                            "no se donde vive", 50000.00,789,
                                 1000000.00);
             System.out.println(gerente);
        }
    }
