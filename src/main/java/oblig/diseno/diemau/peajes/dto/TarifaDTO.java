package oblig.diseno.diemau.peajes.dto;

public class TarifaDTO {
    private String categoria;
    private double monto;

    public TarifaDTO(String categoria, double monto) {
        this.categoria = categoria;
        this.monto = monto;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getMonto() {
        return monto;
    }
}
