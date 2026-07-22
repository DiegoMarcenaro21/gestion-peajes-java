package oblig.diseno.diemau.peajes.dto;

public class VehiculoDTO {

    private String matricula;
    private String modelo;
    private String color;
    private double cantidadTransitos;
    private double montoTotal;

    public VehiculoDTO(String matricula, String modelo, String color, double cantidadTransitos, double montoTotal) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.cantidadTransitos = cantidadTransitos;
        this.montoTotal = montoTotal;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public double getCantidadTransitos() {
        return cantidadTransitos;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

}
