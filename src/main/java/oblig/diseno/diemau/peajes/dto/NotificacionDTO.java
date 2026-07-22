package oblig.diseno.diemau.peajes.dto;

import java.time.LocalDateTime;

public class NotificacionDTO {

    private String fechaNotificacion;
    private String mensaje;

    public NotificacionDTO(LocalDateTime fechaNotificacion, String mensaje) {
        this.fechaNotificacion = fechaNotificacion.toString();
        this.mensaje = mensaje;
    }

    public String getFechaNotificacion() {
        return fechaNotificacion;
    }

    public String getMensaje() {
        return mensaje;
    }

}
