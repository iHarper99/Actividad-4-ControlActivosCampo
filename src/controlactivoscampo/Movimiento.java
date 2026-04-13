package controlactivoscampo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimiento {

    private String fecha;
    private String descripcion;

    public Movimiento(String descripcion) {
        this.fecha = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
        );
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return fecha + " - " + descripcion;
    }
}