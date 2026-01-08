//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Fruta[] fruta = new Fruta[2];
        fruta[0] = new Fruta("Manzana",45.00,10.5, "Rojo");
        fruta[1] = new Fruta("Pera", 50.00, 4.5,"Verde");
        for(int i = 0; i < fruta.length; i++){
            System.out.println(fruta[i]);
        }

        Lacteo[] lacteo = new Lacteo[2];
        lacteo[0] = new Lacteo("Mantequilla",55.50,10,2);
        lacteo[1] = new Lacteo("Quesillo",65.50,12,21);
        for(int i = 0; i < lacteo.length; i++){
            System.out.println(lacteo[i]);
        }

        Limpieza[] limpieza = new Limpieza[2];
        limpieza[0] = new Limpieza("Cloro", 100.00, "cloro", 2.5);
        limpieza[1] = new Limpieza("Jabon liquido", 400.00, "Jabon", 10.5);
        for(int i = 0; i < limpieza.length; i++){
            System.out.println(limpieza[i]);
        }

        NoPerecible[] noPerecible = new NoPerecible[2];
        noPerecible[0] = new NoPerecible("Vegetales", 20.00,10,100);
        noPerecible[1] = new NoPerecible("Leche de Coco", 10.00,1,300);
        for(int i = 0; i < noPerecible.length; i++){
            System.out.println(noPerecible[i]);
        }
    }
}