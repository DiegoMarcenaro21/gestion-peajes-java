package oblig.diseno.diemau.peajes.controlador;

import java.util.List;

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
import oblig.diseno.diemau.peajes.dto.BonificacionDTO;
import oblig.diseno.diemau.peajes.dto.DatosGeneralesDTO;
import oblig.diseno.diemau.peajes.dto.NotificacionDTO;
import oblig.diseno.diemau.peajes.dto.TransitosDto;
import oblig.diseno.diemau.peajes.dto.VehiculoDTO;
import oblig.diseno.diemau.peajes.modelo.PeajeException;
import oblig.diseno.diemau.peajes.modelo.Propietario;
import oblig.diseno.diemau.peajes.modelo.SistemaPropietarios;
import observador.Observable;
import observador.Observador;

@RestController
@RequestMapping("/propietario")
@Scope("session")

public class TableroPropietario implements Observador {

    private Propietario propietario;
    private final ConexionNavegador conexionNavegador;

    public TableroPropietario(@Autowired ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/vistaConectada")
    public List<Respuesta> inicializarVista(@SessionAttribute(name = "Propietario") Propietario p)
            throws PeajeException {

        propietario = p;
        propietario.agregarObservador(this);

        return Respuesta.lista(datosGenerales(), bonificacionesAsignadas(), vehiculos(), transitos(), notificaciones());

    }

    @PostMapping("/vistaCerrada")
    public void salir() {
        if (propietario != null) {
            propietario.quitarObservador(this);
        }

    }

    @PostMapping("/borrarNotificaciones")
    public List<Respuesta> borrarNotificaciones() {
        SistemaPropietarios sistema = SistemaPropietarios.getInstancia();
        sistema.marcarLeidasNotificaciones(propietario);
        sistema.eliminarNotificacionesLeidas(propietario);
        return Respuesta.lista(notificaciones());
    }

    @GetMapping(value = "/registrarSSE", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter registrarSSE() {
        conexionNavegador.conectarSSE();
        return conexionNavegador.getConexionSSE();

    }

    private Respuesta notificaciones() {
        var lista = propietario.getNotificaciones().stream()
                .map(n -> new NotificacionDTO(
                n.getFechaNotificacion(),
                n.getMensaje()))
                .toList();

        return new Respuesta("notificaciones", lista);
    }

    private Respuesta vehiculos() {

        var lista = propietario.getVehiculos().stream()
                .map(v -> {

                    long cantidadTransitos = v.getTransitos().size();
                    double montoTotal = v.getTransitos().stream()
                            .mapToDouble(t -> t.getMontoPagado())
                            .sum();

                    return new VehiculoDTO(
                            v.getMatricula(),
                            v.getModelo(),
                            v.getColor(),
                            cantidadTransitos,
                            montoTotal
                    );
                })
                .toList();

        return new Respuesta("vehiculos", lista);
    }

    private Respuesta transitos() {

        var lista = propietario.getTransitos().stream()
                .map(t -> new TransitosDto(
                t.getPuesto().getNombre(),
                t.getVehiculo().getMatricula(),
                t.getTarifa().getCategoria().getNombre(),
                t.getTarifa().getMonto(),
                t.getBonificacionAplicada() != null ? t.getBonificacionAplicada().getNombre() : "Sin bonificación",
                t.getMontoBonificado(),
                t.getMontoPagado(),
                t.getFechaTransito()
        ))
                .toList();

        return new Respuesta("transitos", lista);
    }

    private Respuesta bonificacionesAsignadas() {

        var lista = propietario.getBonificacionesAsignadas() == null ? List.of()
                : propietario.getBonificacionesAsignadas().stream()
                        .map(b -> new BonificacionDTO(
                        b.getBonificacion().getNombre(),
                        b.getPuesto().getNombre(),
                        b.getFechaAsignada()
                ))
                        .toList();

        return new Respuesta("bonificacionesAsignadas", lista);
    }

    private Respuesta datosGenerales() {
        String nombreCompleto = propietario.getNombre() + " " + propietario.getApellido();
        String estado = propietario.getEstado() != null ? propietario.getEstado().getNombre() : "Sin estado";
        double saldo = propietario.getSaldoActual();

        DatosGeneralesDTO dto = new DatosGeneralesDTO(nombreCompleto, estado, saldo);
        return new Respuesta("datosGenerales", dto);
    }

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Propietario.Eventos.NUEVA_NOTIFICACION)
                || evento.equals(Propietario.Eventos.CAMBIO_SALDO)
                || evento.equals(Propietario.Eventos.NUEVO_TRANSITO)
                || evento.equals(Propietario.Eventos.BONIFICACION_ASIGNADA)
                || evento.equals(Propietario.Eventos.NUEVO_VEHICULO)) {

            List<Respuesta> respuestas = Respuesta.lista(
                    datosGenerales(),
                    bonificacionesAsignadas(),
                    vehiculos(),
                    transitos(),
                    notificaciones());

            conexionNavegador.enviarJSON(respuestas);
        }
    }

}
