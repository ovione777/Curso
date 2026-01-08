package org.ovione777.pootarea23;

public class Guepardo extends Felino{

    public Guepardo(String habitat, float altura, float largo, float peso, String nombreCientifico, float tamanoGarras, int velocidad) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
    }

    @Override
    public String comer() {

        return "Guepardo no come nada";
    }

    @Override
    public String dormir() {
        return "No duerme nada";
    }

    @Override
    public String correr() {
        return "Guepardo no corre, es lento";
    }

    @Override
    public String comunicarse() {
        return "El Guepardo es antisocial";
    }
}
