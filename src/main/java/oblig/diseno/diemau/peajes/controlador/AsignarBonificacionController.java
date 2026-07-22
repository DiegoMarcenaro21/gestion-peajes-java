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
import oblig.diseno.diemau.peajes.dto.AsignacionDTO;
import oblig.diseno.diemau.peajes.dto.ListaBonificacionDTO;
import oblig.diseno.diemau.peajes.dto.PropietarioInfoAsignarBonifDTO;
import oblig.diseno.diemau.peajes.dto.PuestoDTO;
import oblig.diseno.diemau.peajes.modelo.Asignacion;
import oblig.diseno.diemau.peajes.modelo.Bonificacion;
import oblig.diseno.diemau.peajes.modelo.Fachada;
import oblig.diseno.diemau.peajes.modelo.PeajeException;
import oblig.diseno.diemau.peajes.modelo.Propietario;
import oblig.diseno.diemau.peajes.modelo.Puesto;
import observador.Observable;
import observador.Observador;

@RestController
@RequestMapping("/administrador/asignarBonificacion")
@Scope("session")
public class AsignarBonificacionController implements Observador {

    private Propietario propietario;
    private final ConexionNavegador conexionNavegador;

    public AsignarBonificacionController(@Autowired ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/vistaConectada")
    public List<Respuesta> inicializarVista() throws PeajeException {

        return Respuesta.lista(
                listaBonificaciones(),
                listaPuestos()
        );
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

    @PostMapping("/asignar")
    public List<Respuesta> asignar(
            @RequestParam String cedula,
            @RequestParam String nombreBonificacion,
            @RequestParam String nombrePuesto) throws PeajeException {

        if (cedula.isBlank()) {
            throw new PeajeException("Debe ingresar una cédula");
        }

        if (nombreBonificacion.isBlank()) {
            throw new PeajeException("Debe especificar una bonificación");
        }

        if (nombrePuesto.isBlank()) {
            throw new PeajeException("Debe especificar un puesto");
        }

        Propietario p = Fachada.getInstancia().buscarPropietarioPorCedula(cedula);
        if (p == null) {
            throw new PeajeException("No existe el propietario");
        }
        Bonificacion b = Fachada.getInstancia().buscarBonificacion(nombreBonificacion);
        Puesto puesto = Fachada.getInstancia().buscarPuesto(nombrePuesto);

        Asignacion a = Fachada.getInstancia().asignarBonificacionPropietario(p, b, puesto);

        AsignacionDTO dto = new AsignacionDTO(
                a.getFechaAsignada(),
                a.getBonificacion().getNombre(),
                a.getPropietario().getNombre() + " " + a.getPropietario().getApellido(),
                a.getPuesto().getNombre()
        );

        return Respuesta.lista(
                new Respuesta("bonificacionAsignada", dto)
        );
    }

    @PostMapping("/buscarPropietario")
    public List<Respuesta> buscarPropietario(@RequestParam String cedula) throws PeajeException {

        if (cedula.isBlank()) {
            throw new PeajeException("Debe ingresar una cédula");
        }

        Propietario p = Fachada.getInstancia().buscarPropietarioPorCedula(cedula);

        if (this.propietario != null) {
            this.propietario.quitarObservador(this);
        }

        this.propietario = p;
        propietario.agregarObservador(this);

        var asignacionesDTO = p.getBonificacionesAsignadas().stream()
                .map(a -> new AsignacionDTO(
                a.getFechaAsignada(),
                a.getBonificacion().getNombre(),
                a.getPropietario().getNombre() + " " + a.getPropietario().getApellido(),
                a.getPuesto().getNombre()))
                .toList();

        return Respuesta.lista(new Respuesta("propietarioEncontrado",
                new PropietarioInfoAsignarBonifDTO(
                        p.getNombre() + " " + p.getApellido(),
                        p.getEstado().getNombre(),
                        asignacionesDTO
                )));
    }

    private Respuesta listaBonificaciones() {
        var lista = Fachada.getInstancia().obtenerBonificaciones().stream()
                .map(b -> new ListaBonificacionDTO(b.getNombre()))
                .toList();

        return new Respuesta("bonificaciones", lista);
    }

    private Respuesta listaPuestos() {
        var lista = Fachada.getInstancia().obtenerPuestos().stream()
                .map(p -> new PuestoDTO(p.getNombre()))
                .toList();

        return new Respuesta("puestos", lista);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Propietario.Eventos.BONIFICACION_ASIGNADA)) {
            Asignacion ultimaAsignacion = propietario.getBonificacionesAsignadas().get(propietario.getBonificacionesAsignadas().size() - 1);

            AsignacionDTO dto = new AsignacionDTO(
                    ultimaAsignacion.getFechaAsignada(),
                    ultimaAsignacion.getBonificacion().getNombre(),
                    ultimaAsignacion.getPropietario().getNombre() + " " + ultimaAsignacion.getPropietario().getApellido(),
                    ultimaAsignacion.getPuesto().getNombre()
            );

            Respuesta r = new Respuesta("nuevaAsignacion", dto);
            conexionNavegador.enviarJSON(Respuesta.lista(r));

        }
    }

}
