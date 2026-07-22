package oblig.diseno.diemau.peajes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Component
@Scope("session")
public class ConexionNavegador {

    private SseEmitter conexionSSE;

     public void conectarSSE() {

        if (conexionSSE != null) {
            System.out.println("🔄 SSE ya existe, se reutiliza");
            return;
        }

        long timeOut = 30 * 60 * 1000; 
        conexionSSE = new SseEmitter(timeOut);

        conexionSSE.onCompletion(() -> {
            System.out.println("SSE completado");
            conexionSSE = null;
        });

        conexionSSE.onTimeout(() -> {
            System.out.println("SSE timeout");
            conexionSSE = null;
        });
    }

    public void cerrarConexion() {
        try {
            if (conexionSSE != null) {
                conexionSSE.complete();
                conexionSSE = null;
            }
        } catch (Exception e) {
        }
    }

    public SseEmitter getConexionSSE() {
        return conexionSSE;
    }

    public void enviarJSON(Object informacion) {
        try {
            String json = new ObjectMapper().writeValueAsString(informacion);
            enviarMensaje(json);

        } catch (JsonProcessingException e) {
            System.out.println("Error al convertir a JSON:" + e.getMessage());

        }

    }

    public void enviarMensaje(String mensaje) {

        if (conexionSSE == null) {
            System.out.println("⚠️ No hay conexión SSE activa, no se envía nada");
            return;
        }
        try {
            conexionSSE.send(mensaje);
            System.out.println("✅ SSE enviado: " + mensaje);
        } catch (Throwable e) {
            System.out.println("Error al enviar mensaje:" + e.getMessage());
            cerrarConexion();
        }
    }
}
