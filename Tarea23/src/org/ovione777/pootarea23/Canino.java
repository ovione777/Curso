package org.ovione777.pootarea23;

abstract  public class Canino extends Mamifero {
    private String color;
    private float tamañoColmillo;

    public Canino(String habitat, float altura, float largo, float peso, String nombreCientifico, String color, float tamañoColmillo) {
        super(habitat, altura, largo, peso, nombreCientifico);
        this.color = color;
        this.tamañoColmillo = tamañoColmillo;
    }

    public String getColor() {
        return color;
    }

    public float getTamañoColmillo() {
        return tamañoColmillo;
    }
}
