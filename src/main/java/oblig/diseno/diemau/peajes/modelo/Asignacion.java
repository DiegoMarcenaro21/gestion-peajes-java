package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;

public class Asignacion {

    private LocalDateTime fechaAsignada;
    private Bonificacion bonificacion;
    private Propietario propietario;
    private Puesto puesto;

    public Asignacion(LocalDateTime fechaAsignada, Bonificacion bonificacion, Propietario propietario, Puesto puesto) {
        this.fechaAsignada = fechaAsignada;
        this.bonificacion = bonificacion;
        this.propietario = propietario;
        this.puesto = puesto;
    }

    public LocalDateTime getFechaAsignada() {
        return fechaAsignada;
    }

    public Bonificacion getBonificacion() {
        return bonificacion;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public void validar() throws PeajeException {
        if (fechaAsignada == null) {
            throw new PeajeException("La fecha de asignación no puede ser nula");
        }

        if (bonificacion == null) {
            throw new PeajeException("La bonificación no puede ser nula");
        }
        bonificacion.validar();

        if (propietario == null) {
            throw new PeajeException("El propietario no puede ser nulo");
        }
        propietario.validar();

        if (puesto == null) {
            throw new PeajeException("El puesto no puede ser nulo");
        }
        puesto.validar();
    }

}
