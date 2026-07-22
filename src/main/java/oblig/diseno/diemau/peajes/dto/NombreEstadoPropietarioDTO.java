package oblig.diseno.diemau.peajes.dto;

public class NombreEstadoPropietarioDTO {

    private String nombre;
    private String estado;

    public NombreEstadoPropietarioDTO(String nombre, String estado) {
        this.nombre = nombre;
        this.estado = estado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEstado() {
        return estado;
    }
}
