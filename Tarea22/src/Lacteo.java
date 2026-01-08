public class Lacteo extends Producto{
    private int cantidad;
    private int proteina;

    public Lacteo(String nombre, Double precio, int cantidad, int proteina) {
        super(nombre, precio);
        this.cantidad = cantidad;
        this.proteina = proteina;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getProteina() {
        return proteina;
    }

    @Override
    public String toString() {
       StringBuilder sb = new StringBuilder(super.toString());
       sb.append("\nCantidad = ")
               .append(cantidad)
               .append("\nProteina=")
               .append(proteina);
       return sb.toString();
    }
}
