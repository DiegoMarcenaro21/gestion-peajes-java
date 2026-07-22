package oblig.diseno.diemau.peajes.dto;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AsignacionDTO {

    private String fechaAsignacion;
    private String nombreBonificacion;
    private String nombrePropietario;
    private String nombrePuesto;

    private static final DateTimeFormatter FORMATO
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public AsignacionDTO(LocalDateTime fechaAsignacion, String nombreBonificacion, String nombrePropietario, String nombrePuesto) {
        this.fechaAsignacion = fechaAsignacion.format(FORMATO);
        this.nombreBonificacion = nombreBonificacion;
        this.nombrePropietario = nombrePropietario;
        this.nombrePuesto = nombrePuesto;
    }

    public String getNombreBonificacion() {
        return nombreBonificacion;
    }

    public String getFechaAsignacion() {
        return fechaAsignacion;
    }

    public String getNombrePropietario() {
        return nombrePropietario;
    }

    public String getNombrePuesto() {
        return nombrePuesto;
    }
}
