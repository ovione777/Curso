package org.ovione.modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

public class TipoVuelo implements Comparable<TipoVuelo>{

    private String nombre;
    private String origen;
    private String destino;
    private LocalDateTime fechaLlegada;
    private Integer cantidadPasajeros;

    public TipoVuelo(String nombre, String origen, String destino, LocalDateTime fechaLlegada, Integer cantidadPasajeros) {
        this.nombre = nombre;
        this.origen = origen;
        this.destino = destino;
        this.fechaLlegada = fechaLlegada;
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public String getNombre() {
        return nombre;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getFechaLlegada() {
        return fechaLlegada;
    }

    public Integer getCantidadPasajeros() {
        return cantidadPasajeros;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(this.getNombre());
        sb.append(",");
        sb.append(origen + "," + destino + ","  + fechaLlegada + "," + cantidadPasajeros);
        return sb.toString();
    }


    @Override
    public int compareTo(TipoVuelo tipoVuelo) {
       return this.nombre.compareTo(tipoVuelo.getNombre());
    }
}
