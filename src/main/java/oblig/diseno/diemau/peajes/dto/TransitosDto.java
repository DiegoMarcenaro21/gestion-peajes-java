package oblig.diseno.diemau.peajes.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransitosDto {

    private String puestoNombre;
    private String vehiculoMatricula;
    private String tarifaNombre;
    private double montoTarifa;
    private String bonificacionNombre;
    private double montoBonificado;
    private double montoPagado;
    private String fechaTransito;

    private static final DateTimeFormatter FORMATO
            = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public TransitosDto(String puestoNombre, String vehiculoMatricula, String tarifaNombre, double montoTarifa,
            String bonificacionNombre, double montoBonificado, double montoPagado, LocalDateTime fechaTransito) {
        this.puestoNombre = puestoNombre;
        this.vehiculoMatricula = vehiculoMatricula;
        this.tarifaNombre = tarifaNombre;
        this.montoTarifa = montoTarifa;
        this.bonificacionNombre = bonificacionNombre;
        this.montoBonificado = montoBonificado;
        this.montoPagado = montoPagado;
        this.fechaTransito = fechaTransito.format(FORMATO);
    }

    public String getVehiculoMatricula() {
        return vehiculoMatricula;
    }

    public String getTarifaNombre() {
        return tarifaNombre;
    }

    public double getMontoTarifa() {
        return montoTarifa;
    }

    public String getBonificacionNombre() {
        return bonificacionNombre;
    }

    public double getMontoBonificado() {
        return montoBonificado;
    }

    public String getPuestoNombre() {
        return puestoNombre;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public String getFechaTransito() {
        return fechaTransito;
    }

}
