import java.util.Scanner;

public class Tarea19 {
    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        int tamanio = 0;
        int mitad = 0;
        String[][] marca;
        try {
            System.out.println("Ingrese el tamaño de la matriz");
            tamanio = scanner.nextInt();
            if (tamanio == 0) {
                System.out.println("ERROR");
                return;
            }
            marca = new String[tamanio][tamanio];
            mitad = tamanio / 2;
            System.out.println(mitad);
            for (int i = 0; i < marca.length; i++) {
                for (int j = 0; j < marca[i].length; j++) {
                    if(i < mitad && j == 0 ){
                        marca[i][j] = "1";
                    }else if (i < mitad){
                        marca[i][j] = "0";
                    }else if (i == mitad){
                        marca[i][j] = "1";
                    }else if(j == 0 || j == marca.length - 1) {
                       marca[i][j] = "1";
                    }else{
                        marca[i][j] = "0";
                    }
                }
            }
            for(int i=0; i < marca.length; i++) {
                for (int j = 0; j < marca[i].length; j++) {
                    System.out.print(marca[i][j]);
                }
                System.out.println("");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

