package org.ovione777.pootarea23;

public class Perro extends Canino{
    private Integer fuerzaMordida;

    public Perro(String habitat, float altura, float largo, float peso, String nombreCientifico, String color, float tamañoColmillo, Integer fuerzaMordida) {
        super(habitat, altura, largo, peso, nombreCientifico, color, tamañoColmillo);
        this.fuerzaMordida = fuerzaMordida;
    }

    @Override
    public String comer() {
        return "El Perro come croquetas";
    }

    @Override
    public String dormir() {
        return "El perro duerme todo el dia";
    }

    @Override
    public String correr() {
        return "Corre para ir al pupu";
    }

    @Override
    public String comunicarse() {
        return "Ladra para comunicarse";
    }
}
