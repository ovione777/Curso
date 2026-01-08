package org.ovione777.pootarea23;

public class Tigre extends Felino{
    private String especieTigre;

    public Tigre(String habitat, float altura, float largo, float peso, String nombreCientifico, float tamanoGarras, int velocidad, String especieTigre) {
        super(habitat, altura, largo, peso, nombreCientifico, tamanoGarras, velocidad);
        this.especieTigre = especieTigre;
    }

    @Override
    public String comer() {
        return "La especie de tigre:"  + especieTigre + "come de todo";
    }

    @Override
    public String dormir() {
        return "El tigre es muy dormilon";
    }

    @Override
    public String correr() {
        return "La velocidad para corre del tigre es :" + getVelocidad();
    }

    @Override
    public String comunicarse() {
        return "No se comunica el tigre";
    }
}
