package org.ovione777.pootarea23;

public class Lobo extends Canino{
    private Integer numCamada;
    private String especieLobo;

    public Lobo(String habitat, float altura, float largo, float peso, String nombreCientifico, String color, float tamañoColmillo, Integer numCamada, String especieLobo) {
        super(habitat, altura, largo, peso, nombreCientifico, color, tamañoColmillo);
        this.numCamada = numCamada;
        this.especieLobo = especieLobo;
    }

    @Override
    public String comer() {
        return "El lobo usa los colmillos:"  + getTamañoColmillo();
    }

    @Override
    public String dormir() {
        return "El lobo duerme en el dia";
    }

    @Override
    public String correr() {
        return "La velocidad del lobo es rapidez";
    }

    @Override
    public String comunicarse() {
        return "Se  comunica mientras aulla";
    }
}
