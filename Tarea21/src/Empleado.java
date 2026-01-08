public class Empleado extends Persona{
    Double remuneracion;
    int empleadoId;

    public Empleado(String nombre, String apellido, String numeroFiscal, String direccion, Double remuneracion, int empleadoId ) {
        super(nombre, apellido, numeroFiscal, direccion);
        this.remuneracion = remuneracion;
        this.empleadoId = empleadoId;
    }

    public Double getRemuneracion() {
        return remuneracion;
    }

    public int getEmpleadoId() {
        return empleadoId;
    }

    public void aumentarRemuneracion(int porcentaje){
        remuneracion += Math.round(remuneracion * ((float) porcentaje / 100));
        System.out.println("Nueva Remuneración = " + remuneracion);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("\nempleadoId=")
                .append(empleadoId)
                .append("\nremuneracion =")
                .append(remuneracion);
        return sb.toString();
    }
}
