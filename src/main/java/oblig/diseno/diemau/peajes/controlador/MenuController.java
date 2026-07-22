package oblig.diseno.diemau.peajes.controlador;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import oblig.diseno.diemau.peajes.ConexionNavegador;
import oblig.diseno.diemau.peajes.modelo.Administrador;

@RestController
@RequestMapping("/menu")
@Scope("session")
public class MenuController {

    private final ConexionNavegador conexionNavegador;
    private static final Logger logger = LoggerFactory.getLogger(MenuController.class);

    public MenuController(@Autowired ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        logger.info("[SSE] registrarSSE called for session");
        conexionNavegador.conectarSSE();
        logger.info("[SSE] created emitter: {}", (conexionNavegador.getConexionSSE() != null));
        return conexionNavegador.getConexionSSE();

    }

    @PostMapping("/vistaConectada")
    public List<Respuesta> inicializarVista(@SessionAttribute(name = "Admin") Administrador a) {

        return Respuesta.lista(new Respuesta("nombreCompleto", a.getNombre() + a.getApellido()));

    }
}
