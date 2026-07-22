package oblig.diseno.diemau.peajes.dto;

public class EmularTransitoDTO {

    private String nombreCompleto;
    private String estadoPropietario;
    private String categoriaVehiculo;
    private String bonificacionAplicada;
    private double montoPagado;
    private double saldo;

    public EmularTransitoDTO(String nombreCompleto, String estadoPropietario, String categoriaVehiculo,
            String bonificacionAplicada, double montoPagado, double saldo) {
        this.nombreCompleto = nombreCompleto;
        this.estadoPropietario = estadoPropietario;
        this.categoriaVehiculo = categoriaVehiculo;
        this.bonificacionAplicada = bonificacionAplicada;
        this.montoPagado = montoPagado;
        this.saldo = saldo;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getEstadoPropietario() {
        return estadoPropietario;
    }

    public String getCategoriaVehiculo() {
        return categoriaVehiculo;
    }

    public String getBonificacionAplicada() {
        return bonificacionAplicada;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public double getSaldo() {
        return saldo;
    }
    
    

}
