package oblig.diseno.diemau.peajes.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import oblig.diseno.diemau.peajes.ConexionNavegador;
import oblig.diseno.diemau.peajes.dto.EstadoDTO;
import oblig.diseno.diemau.peajes.dto.NombreEstadoPropietarioDTO;
import oblig.diseno.diemau.peajes.modelo.Estado;
import oblig.diseno.diemau.peajes.modelo.Fachada;
import oblig.diseno.diemau.peajes.modelo.PeajeException;
import oblig.diseno.diemau.peajes.modelo.Propietario;
import observador.Observable;
import observador.Observador;

@RestController
@RequestMapping("/administrador/cambiarEstado")
@Scope("session")
public class CambiarEstadoController implements Observador {

    private Propietario propietario;
    private final ConexionNavegador conexionNavegador;

    public CambiarEstadoController(@Autowired ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/vistaConectada")
    public List<Respuesta> inicializarVista() throws PeajeException {
        return Respuesta.lista(listaDeEstados());
    }

    @PostMapping("/vistaCerrada")
    public void salir() {
        if (propietario != null) {
            propietario.quitarObservador(this);
        }
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();
    }

    private Respuesta listaDeEstados() {
        var lista = Fachada.getInstancia().obtenerEstados().stream()
                .map(e -> new EstadoDTO(e.getNombre()))
                .toList();

        return new Respuesta("listaEstados", lista);
    }

    @PostMapping("/buscarPropietario")
    public List<Respuesta> buscarPropietario(@RequestParam String cedula) throws PeajeException {
        if (cedula.isBlank()) {
            throw new PeajeException("Debe ingresar una cédula");
        }

        Propietario p = Fachada.getInstancia().buscarPropietarioPorCedula(cedula);
        if (p == null) {
            throw new PeajeException("No existe el propietario");
        }

        if (this.propietario != null) {
            this.propietario.quitarObservador(this);
        }

        this.propietario = p;
        propietario.agregarObservador(this);

        return Respuesta.lista(
                new Respuesta("propietarioEncontrado",
                        new NombreEstadoPropietarioDTO(
                                p.getNombre() + " " + p.getApellido(),
                                p.getEstado().getNombre()
                        ))
        );
    }

    @PostMapping("/cambiarEstado")
    public List<Respuesta> cambiarEstado(
            @RequestParam String cedula,
            @RequestParam String nombreEstado) throws PeajeException {

        if (cedula.isBlank()) {
            throw new PeajeException("Debe ingresar una cédula");
        }
        if (nombreEstado.isBlank()) {
            throw new PeajeException("Debe especificar un estado");
        }

        Propietario p = Fachada.getInstancia().buscarPropietarioPorCedula(cedula);
        Estado estado = Fachada.getInstancia().buscarEstadoPorNombre(nombreEstado);

        if (p == null) {
            throw new PeajeException("No existe el propietario");
        }
        if (p.getEstado().equals(estado)) {
            throw new PeajeException("El propietario ya está en estado " + estado.getNombre());
        }

        Estado estadoCambiado = Fachada.getInstancia().cambiarEstadoPropietario(p, estado);

        return Respuesta.lista(new Respuesta("estadoCambiado", new EstadoDTO(estadoCambiado.getNombre())));
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Propietario.Eventos.CAMBIO_ESTADO)) {

            EstadoDTO dto = new EstadoDTO(propietario.getEstado().getNombre());
            Respuesta r = new Respuesta("estadoActualizado", dto);

            conexionNavegador.enviarJSON(Respuesta.lista(r));
        }
    }
}
