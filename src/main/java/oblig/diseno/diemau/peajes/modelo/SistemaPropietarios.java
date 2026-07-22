package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class SistemaPropietarios {

    private ArrayList<Propietario> propietarios = new ArrayList<>();
    private ArrayList<Estado> estados = new ArrayList<>();
    private static SistemaPropietarios instancia;

    private SistemaPropietarios() {
    }

    public static SistemaPropietarios getInstancia() {
        if (instancia == null) {
            instancia = new SistemaPropietarios();
        }
        return instancia;
    }

    private Usuario login(String cedula, String contrasena, ArrayList lista) {
        Usuario usuario;

        for (Object obj : lista) {
            usuario = (Usuario) obj;
            if (usuario.getCedula().equals(cedula) && usuario.getContrasena().equals(contrasena)) {
                return usuario;
            }
        }

        return null;
    }

    public Propietario logInPropietario(String cedula, String contrasena) throws PeajeException {
        Propietario propietario = (Propietario) login(cedula, contrasena, propietarios);
        if (propietario == null) {
            throw new PeajeException("Acceso denegado");
        }

        if (!propietario.puedeLoguearse()) {
            throw new PeajeException("Usuario deshabilitado, no puede ingresar al sistema");
        }

        return propietario;
    }

    public void logOutPropietario(Propietario propietario) throws PeajeException {

        if (propietario == null) {
            throw new PeajeException("No hay propietario logueado");
        }
    }

    public void registrarPropietario(String nombre, String apellido, String contrasena, String cedula,
            float saldoActual, float saldoMinimo, Estado estado) throws PeajeException {

        Propietario propietario = new Propietario(nombre, apellido, contrasena, cedula, saldoActual, saldoMinimo,
                estado);
        propietario.validar();
        propietarios.add(propietario);
    }

    public Propietario buscarPropietarioPorCedula(String cedula) throws PeajeException {
        for (Propietario propietario : propietarios) {
            if (propietario.getCedula().equals(cedula)) {
                return propietario;
            }
        }
        throw new PeajeException("Propietario no encontrado");
    }

    public Estado cambiarEstadoPropietario (Propietario propietario, Estado nuevoEstado) throws PeajeException { 
        return propietario.cambiarEstado(nuevoEstado);
    }

    public ArrayList<Estado> obtenerEstados() {
        return estados;
    }

    public Estado registrarEstado(String nombreEstado) throws PeajeException {
        for (Estado estado : estados) {
            if (estado.getNombre().equals(nombreEstado)) {
                throw new PeajeException("El estado '" + nombreEstado + "' ya está registrado.");
            }
        }

        Estado nuevoEstado = null;
        switch (nombreEstado) {
            case "Habilitado":
                nuevoEstado = new EstadoHabilitado();
                break;
            case "Deshabilitado":
                nuevoEstado = new EstadoDeshabilitado();
                break;
            case "Penalizado":
                nuevoEstado = new EstadoPenalizado();
                break;
            case "Suspendido":
                nuevoEstado = new EstadoSuspendido();
                break;
            default:
                throw new PeajeException("Nombre de estado inválido: '" + nombreEstado
                        + "'. Los estados válidos son: Habilitado, Deshabilitado, Penalizado, Suspendido.");
        }

        estados.add(nuevoEstado);

        return nuevoEstado;
    }

    public Asignacion asignarBonificacion(Propietario propietario, Bonificacion bonificacion, Puesto puesto) throws PeajeException {

        return propietario.asignarBonificacion(propietario, bonificacion, puesto);
    }

    public Transito registrarTransito(String matricula, Puesto puesto, LocalDateTime fecha) throws PeajeException {
        Vehiculo vehiculo = null;
        Propietario propietario = null;

        for (Propietario p : propietarios) {
            vehiculo = p.buscarVehiculoPorMatricula(matricula);
            if (vehiculo != null) {
                propietario = p;
                break;
            }
        }

        if (propietario == null) {
            throw new PeajeException("No existe el vehículo");
        }

        return propietario.registrarTransito(matricula, puesto, fecha);
    }

    public void marcarLeidasNotificaciones(Propietario propietario) {
        propietario.marcarLeidasNotificaciones();
    }

    public void eliminarNotificacionesLeidas(Propietario propietario) {
        propietario.eliminarNotificacionesLeidas();
    }

    public Estado buscarEstadoPorNombre(String nombreEstado) {
      

        for (Estado estado : estados) {
            if (estado.getNombre().equals(nombreEstado)) {
                return estado;
            }
        }
        return null;
    }

}
