package org.ovione777.pootarea23;

public class Leon extends Felino{
    private Integer numManada;
    private Float potenciaRugidoDecibel;

    public Leon(String habitat, float altura, float largo, float peso, String nombreCientifico, float tamanoGarras, int velocidad, Integer numManada, Float potenciaRugidoDecibel) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
        this.numManada = numManada;
        this.potenciaRugidoDecibel = potenciaRugidoDecibel;
    }

    @Override
    public String comer() {
        return "El Leon come en la manada #" + numManada;
    }

    @Override
    public String dormir() {
        return "El leon duerme pero la potencia de su rugido es de :" + potenciaRugidoDecibel;
    }

    @Override
    public String correr() {
        return "El leon corre rapido";
    }

    @Override
    public String comunicarse() {
        return "El leon cuesta comunicarse";
    }
}
