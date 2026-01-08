public class AlfaNumericoTarea implements Runnable {

    private Tipo tipo;

    public AlfaNumericoTarea(Tipo tipo) {
        this.tipo = tipo;
    }

    @Override
    public void run() {
            String numero = "";
            String letras = "";
            if(tipo.equals(Tipo.NUMERO)){
                numero = "";
                for (int i= 1; i < 10; i++){
                    if (i==1){
                        //System.out.println("Numero = " + i);
                    }else {
                        //System.out.println("," + i );
                    }
                    numero = numero + ","  + i;
                }
                System.out.println(numero);
            }else{
                letras = "";
                for(char letra = 'A'; letra <= 'Z'; letra++ ){
                    if(letra == 'A'){
                        //System.out.println("Letra = " + letra );
                    }else {
                        //System.out.println("," + letra);
                    }
                    letras = letras + "," + letra;
                }
                System.out.println(letras);
            }
            System.out.println();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
