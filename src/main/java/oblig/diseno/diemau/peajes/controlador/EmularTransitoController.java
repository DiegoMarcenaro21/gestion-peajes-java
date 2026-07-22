package oblig.diseno.diemau.peajes.controlador;

import java.time.LocalDateTime;
import java.util.ArrayList;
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
import oblig.diseno.diemau.peajes.dto.EmularTransitoDTO;
import oblig.diseno.diemau.peajes.dto.PuestoDTO;
import oblig.diseno.diemau.peajes.dto.TarifaDTO;
import oblig.diseno.diemau.peajes.modelo.Fachada;
import oblig.diseno.diemau.peajes.modelo.PeajeException;
import oblig.diseno.diemau.peajes.modelo.Propietario;
import oblig.diseno.diemau.peajes.modelo.Puesto;
import oblig.diseno.diemau.peajes.modelo.Tarifa;
import oblig.diseno.diemau.peajes.modelo.Transito;
import observador.Observable;
import observador.Observador;

@RestController
@RequestMapping("/propietario/emularTransito")
@Scope("session")
public class EmularTransitoController implements Observador {

    private Propietario propietario;
    private final ConexionNavegador conexionNavegador;

    public EmularTransitoController(@Autowired ConexionNavegador conexionNavegador) {
        this.conexionNavegador = conexionNavegador;
    }

    @PostMapping("/vistaConectada")
    public List<Respuesta> inicializarVista() throws PeajeException {

        return Respuesta.lista(puestos());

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

    @Override
    public void actualizar(Object evento, Observable origen) {
        if (evento.equals(Propietario.Eventos.NUEVO_TRANSITO)) {
            List<Transito> transitosActualizados = propietario.getTransitos();

            Transito ultimoTransito = transitosActualizados.get(transitosActualizados.size() - 1);

            String bonif = (ultimoTransito.getBonificacionAplicada() != null)
                    ? ultimoTransito.getBonificacionAplicada().getNombre()
                    : "Sin bonificación";

            String mensaje = "Propietario: " + propietario.getNombre() + " " + propietario.getApellido()
                    + ", Estado: " + propietario.getEstado().getNombre()
                    + ", Categoría vehículo: " + ultimoTransito.getVehiculo().getCategoria()
                    + ", Bonificación: " + bonif
                    + ", Costo tránsito: $" + ultimoTransito.getMontoPagado()
                    + ", Saldo restante: $" + propietario.getSaldoActual();

            Respuesta r = new Respuesta("nuevoTransito", mensaje);
            conexionNavegador.enviarJSON(Respuesta.lista(r));
        }
    }

    @PostMapping("/tarifasPuesto")
    public List<Respuesta> tarifasPuesto(@RequestParam String nombrePuesto) throws PeajeException {

        if (nombrePuesto.isBlank()) {
            throw new PeajeException("Ingrese un nombre de puesto");
        }

        Puesto puesto = Fachada.getInstancia().buscarPuesto(nombrePuesto);
        ArrayList<Tarifa> tarifas = Fachada.getInstancia().obtenerTarifasPuesto(puesto);

        var listaDTO = tarifas.stream()
                .map(t -> new TarifaDTO(
                t.getCategoria().getNombre(),
                t.getMonto()))
                .toList();

        return Respuesta.lista(new Respuesta("tarifasPuesto", listaDTO));
    }

    @PostMapping("/emularTransito")
    public List<Respuesta> emularTransito(@RequestParam String matricula, @RequestParam String nombrePuesto,
            @RequestParam String fechaHora) throws PeajeException {
        if (nombrePuesto.isBlank()) {
            throw new PeajeException("Ingrese un nombre de puesto");
        }
        if (matricula.isBlank()) {
            throw new PeajeException("Ingrese una matricula");
        }
        if (fechaHora.isBlank()) {
            throw new PeajeException("Ingrese una fecha");
        }

        LocalDateTime fecha = LocalDateTime.parse(fechaHora);
        Puesto puesto = Fachada.getInstancia().buscarPuesto(nombrePuesto);

        Transito t = Fachada.getInstancia().registrarTransito(matricula, puesto, fecha);
        Propietario p = t.getVehiculo().getPropietario();
        if (p == null) {
            throw new PeajeException("No existe el propietario");
        }

        this.propietario = p;
        propietario.agregarObservador(this);

        String bonif = (t.getBonificacionAplicada() != null)
                ? t.getBonificacionAplicada().getNombre()
                : "Sin bonificación";

        EmularTransitoDTO dto = new EmularTransitoDTO(
                p.getNombre() + " " + p.getApellido(),
                p.getEstado().getNombre(),
                t.getVehiculo().getCategoria().getNombre(),
                bonif,
                t.getMontoPagado(),
                p.getSaldoActual());
        return Respuesta.lista(new Respuesta("transitoRegistrado", dto));

    }

    private Respuesta puestos() {
        var lista = Fachada.getInstancia().obtenerPuestos().stream()
                .map(p -> new PuestoDTO(p.getNombre()))
                .toList();

        return new Respuesta("puestos", lista);
    }

}
