package oblig.diseno.diemau.peajes.dto;

import java.util.List;

public class PropietarioInfoAsignarBonifDTO {

    private String nombreCompleto;
    private String nombreEstado;
    private List<AsignacionDTO> asignaciones;

    public PropietarioInfoAsignarBonifDTO(String nombreCompleto, String nombreEstado, List<AsignacionDTO> asignaciones) {
        this.nombreCompleto = nombreCompleto;
        this.nombreEstado = nombreEstado;
        this.asignaciones = asignaciones;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getNombreEstado() {
        return nombreEstado;
    }

    public List<AsignacionDTO> getAsignaciones() {
        return asignaciones;
    }

}
