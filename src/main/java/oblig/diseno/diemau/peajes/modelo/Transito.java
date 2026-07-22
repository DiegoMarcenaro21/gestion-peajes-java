package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;

public class Transito {

    private int id;
    private Vehiculo vehiculo;
    private Puesto puesto;
    private Tarifa tarifa;
    private Bonificacion bonificacionAplicada;
    private double montoPagado;
    private double montoBonificado;
    private LocalDateTime fechaTransito;
    private Propietario propietario;

    public Transito(Vehiculo vehiculo, Puesto puesto, Tarifa tarifa, LocalDateTime fechaTransito) {
        this.vehiculo = vehiculo;
        this.puesto = puesto;
        this.tarifa = tarifa;
        this.fechaTransito = fechaTransito;
        this.propietario = vehiculo.getPropietario();
    }

    public int getId() {
        return id;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public Tarifa getTarifa() {
        return tarifa;
    }

    public Bonificacion getBonificacionAplicada() {
        return bonificacionAplicada;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public double getMontoBonificado() {
        return montoBonificado;
    }

    public LocalDateTime getFechaTransito() {
        return fechaTransito;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setMontoBonificado(double montoBonificado2) {
        this.montoBonificado = montoBonificado2;
    }

    public void setMontoFinal(double montoFinal) {
        this.montoPagado = montoFinal;
    }

    public void setBonificacionAplicada(Bonificacion bonificacionAplicada) {
        this.bonificacionAplicada = bonificacionAplicada;
    }

    public void validar() throws PeajeException {
    if (vehiculo == null) {
        throw new PeajeException("El vehículo no puede ser nulo");
    }
    
    vehiculo.validar();

    if (puesto == null) {
        throw new PeajeException("El puesto no puede ser nulo");
    }

    if (tarifa == null) {
        throw new PeajeException("La tarifa no puede ser nula");
    }

    if (fechaTransito == null) {
        throw new PeajeException("La fecha del tránsito no puede ser nula");
    }

    if (propietario == null) {
        throw new PeajeException("El propietario no puede ser nulo");
    }

    if (montoPagado < 0) {
        throw new PeajeException("El monto pagado no puede ser negativo");
    }

    if (montoBonificado < 0) {
        throw new PeajeException("El monto bonificado no puede ser negativo");
    }

    if (bonificacionAplicada != null && montoBonificado > tarifa.getMonto()) {
        throw new PeajeException("El monto bonificado no puede exceder la tarifa");
    }
}

}
