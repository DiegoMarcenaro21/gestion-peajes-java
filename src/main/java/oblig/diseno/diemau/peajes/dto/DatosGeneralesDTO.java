package oblig.diseno.diemau.peajes.dto;

public class DatosGeneralesDTO {
    private String nombreCompleto;
    private String estado;
    private double saldo;

    public DatosGeneralesDTO(String nombreCompleto, String estado, double saldo) {
        this.nombreCompleto = nombreCompleto;
        this.estado = estado;
        this.saldo = saldo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getEstado() {
        return estado;
    }

    public double getSaldo() {
        return saldo;
    }
}
