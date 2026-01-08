import org.ovione777.pootarea23.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Mamifero[] mamiferos = new Mamifero[6];
        mamiferos[0] = new Leon("Selva", 100, 10, 5, "Leon", 30, 10, 4, 2f);
        mamiferos[1] = new Guepardo("Selva", 20, 10, 4, "Guepardo", 4, 1);
        mamiferos[2] = new Lobo("Selva", 2.4f, 4.5f, 4.2f, "Lobo", "Azul", 12, 3, "Colmillo Blanco");
        mamiferos[3] = new Perro("Casa", 1.4f, 3.4f, 2.4f, "Perro", "Amarillo", 4, 3);
        mamiferos[4] = new Tigre("Selva", 4.4f, 2.3f, 4.4f, "Tigre", 4f, 10, "Tigreado");
        for(Mamifero animal:mamiferos){
            System.out.println(animal);
        }
    }
}