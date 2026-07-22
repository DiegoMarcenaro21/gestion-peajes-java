package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;


public class Notificacion {

    private LocalDateTime fechaNotificacion;
    private String mensaje;
    private Boolean leida;
    private Propietario propietario;

    public Notificacion(LocalDateTime fechaNotificacion, String mensaje, Boolean leida, Propietario propietario) {
        this.fechaNotificacion = fechaNotificacion;
        this.mensaje = mensaje;
        this.leida = leida;
        this.propietario = propietario;
    }

    public LocalDateTime getFechaNotificacion() {
        return fechaNotificacion;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Boolean getLeida() {
        return leida;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setLeida(boolean b) {
        this.leida = b;
    }

    public void validar() throws PeajeException {
    if (fechaNotificacion == null) {
        throw new PeajeException("La fecha de la notificación no puede ser nula");
    }

    if (mensaje == null || mensaje.trim().isEmpty()) {
        throw new PeajeException("El mensaje de la notificación no puede estar vacío");
    }

    if (propietario == null) {
        throw new PeajeException("El propietario de la notificación no puede ser nulo");
    }

    propietario.validar();
}

}
