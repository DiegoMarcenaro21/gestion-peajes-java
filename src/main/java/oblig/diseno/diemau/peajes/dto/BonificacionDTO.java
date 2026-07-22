package oblig.diseno.diemau.peajes.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BonificacionDTO {
    private String nombre;
    private String nombrePuesto;
    private String fechaAsignacion;

       private static final DateTimeFormatter FORMATO
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

       public BonificacionDTO(String nombre, String nombrePuesto, LocalDateTime fechaAsignacion) {
        this.nombre = nombre;
        this.nombrePuesto = nombrePuesto;
        this.fechaAsignacion = fechaAsignacion.format(FORMATO);
       }

       public String getNombre() {
           return nombre;
       }

       public String getNombrePuesto() {
           return nombrePuesto;
       }

       public String getFechaAsignacion() {
           return fechaAsignacion;
       }

            

}
