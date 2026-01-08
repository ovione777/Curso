import java.util.Scanner;

public class Tarea18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int tamanio = 0;
        String [][] marca;
        try{
            System.out.println("Ingrese el tamaño de la matriz");
            tamanio = scanner.nextInt();
            if(tamanio == 0){
                System.out.println("ERROR");
                return;
            }
            marca = new String[tamanio][tamanio];
            for(int i=0; i < marca.length; i++){
                for(int j=0; j < marca[i].length; j++){
                    if(i == j || (j == marca.length  - i - 1) ){
                        marca[i][j] = "X";
                    }else{
                        marca[i][j] = "_";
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
