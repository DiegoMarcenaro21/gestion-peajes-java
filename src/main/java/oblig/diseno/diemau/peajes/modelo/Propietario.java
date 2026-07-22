package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Propietario extends Usuario {

    private double saldoActual;
    private double saldoMinimo;
    private Estado estado;
    private ArrayList<Asignacion> bonificacionesAsignadas;
    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Notificacion> notificaciones;
    private ArrayList<Transito> transitos;

    public enum Eventos {
        NUEVA_NOTIFICACION, CAMBIO_SALDO, NUEVO_TRANSITO, BONIFICACION_ASIGNADA, NUEVO_VEHICULO, CAMBIO_ESTADO
    }

    public Propietario(String nombre, String apellido, String contrasena, String cedula, double saldoActual,
            double saldoMinimo, Estado estado) {
        super(nombre, apellido, contrasena, cedula);
        this.saldoActual = saldoActual;
        this.saldoMinimo = saldoMinimo;
        this.estado = estado;
        this.bonificacionesAsignadas = new ArrayList<>();
        this.vehiculos = new ArrayList<>();
        this.notificaciones = new ArrayList<>();
        this.transitos = new ArrayList<>();
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public double getSaldoMinimo() {
        return saldoMinimo;
    }

    public Estado getEstado() {
        return estado;
    }

    public ArrayList<Asignacion> getBonificacionesAsignadas() {
        return bonificacionesAsignadas;
    }

    public ArrayList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public ArrayList<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    public ArrayList<Transito> getTransitos() {
        return transitos;
    }

    public Estado cambiarEstado(Estado nuevoEstado) throws PeajeException {

        Estado estadoAnterior = this.estado;

        if (estadoAnterior.equals(nuevoEstado)) {
            throw new PeajeException("El propietario ya está en estado '" + nuevoEstado.getNombre() + "'");
        }

        nuevoEstado.validar();
        this.estado = nuevoEstado;

        LocalDateTime fecha = LocalDateTime.now();

        Notificacion n = new Notificacion(
                fecha,
                "Se ha cambiado tu estado en el sistema. Tu estado actual es " + this.getEstado().getNombre(),
                false,
                this
        );

        n.validar();
        this.generarNotificacion(n);

        avisar(Eventos.CAMBIO_ESTADO);
        Fachada.getInstancia().avisar(Fachada.Eventos.CAMBIO_ESTADO);

        return nuevoEstado;
    }

    public Asignacion asignarBonificacion(Propietario propietario, Bonificacion bonificacion, Puesto puesto)
            throws PeajeException {

        this.getEstado().asignarBonificacion(this);

        boolean deshabilitado = this.getEstado().getNombre().equalsIgnoreCase("Deshabilitado");

        if (deshabilitado) {
            throw new PeajeException("El propietario esta deshabilitado. No se pueden asignar bonificaciones");
        }

        if (bonificacion == null) {
            throw new PeajeException("Debe especificar una bonificación");
        }

        if (puesto == null) {
            throw new PeajeException("Debe especificar un puesto");
        }

        for (Asignacion asignacion : propietario.getBonificacionesAsignadas()) {
            if (asignacion.getPuesto().equals(puesto)) {
                throw new PeajeException("El propietario ya tiene una bonificación asignada para este puesto.");
            }
        }

        Asignacion nuevaAsignacion = new Asignacion(LocalDateTime.now(), bonificacion, propietario, puesto);
        propietario.getBonificacionesAsignadas().add(nuevaAsignacion);
        avisar(Eventos.BONIFICACION_ASIGNADA);
        Fachada.getInstancia().avisar(Fachada.Eventos.BONIFICACION_ASIGNADA);
        return nuevaAsignacion;
    }

    public boolean puedeLoguearse() {
        return this.getEstado().puedeLoguearse(this);
    }

    public void actualizarSaldo(double montoAdebitar) {
        this.saldoActual = saldoActual - montoAdebitar;
    }

    public void actualizarSaldoMinimo(double saldoMinimo) {
        this.saldoMinimo = saldoMinimo;
    }

    public Vehiculo buscarVehiculoPorMatricula(String matricula) {
        Vehiculo vehiculo = null;
        for (Vehiculo v : this.vehiculos) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) {
                vehiculo = v;
                break;
            }
        }

        return vehiculo;
    }

    public Transito registrarTransito(String matricula, Puesto puesto, LocalDateTime fecha) throws PeajeException {

        Vehiculo vehiculo = this.buscarVehiculoPorMatricula(matricula);
        if (vehiculo == null) {
            throw new PeajeException("No existe el vehículo");
        }

        this.getEstado().registrarTransito(this);

        Tarifa tarifa = puesto.buscarTarifaPorCategoriaVehiculo(vehiculo.getCategoria());
        if (tarifa == null) {
            throw new PeajeException("No existe ninguna tarifa para esta categoría");
        }

        double monto = tarifa.getMonto();
        double montoBonificado = 0;
        double montoFinal = 0;

        Transito transito = new Transito(vehiculo, puesto, tarifa, fecha);

        boolean penalizado = this.getEstado().getNombre().equalsIgnoreCase("Penalizado");
        boolean deshabilitado = this.getEstado().getNombre().equalsIgnoreCase("Deshabilitado");
        boolean suspendido = this.getEstado().getNombre().equalsIgnoreCase("Suspendido");
        if (!penalizado && !deshabilitado && !suspendido) {
            for (Asignacion asignacion : bonificacionesAsignadas) {
                if (asignacion.getPuesto().equals(puesto)) {
                    Bonificacion bonificacion = asignacion.getBonificacion();
                    montoBonificado = bonificacion.montoBonificado(monto, transito, asignacion);
                    transito.setBonificacionAplicada(bonificacion);
                    transito.setMontoBonificado(montoBonificado);
                    break;
                }
            }
        }

        montoFinal = monto - montoBonificado;
        transito.setMontoFinal(montoFinal);

        if (saldoActual < saldoMinimo) {
            Notificacion n = new Notificacion(fecha,
                    "Tu saldo actual es de $" + this.getSaldoActual() + ". Te recomendamos hacer una recarga",
                    false, this);

            n.validar();
            this.generarNotificacion(n);
        }

        if (saldoActual < montoFinal) {

            throw new PeajeException("Saldo insuficiente: " + saldoActual);

        }

        this.actualizarSaldo(montoFinal);
        avisar(Eventos.CAMBIO_SALDO);
        Fachada.getInstancia().avisar(Fachada.Eventos.CAMBIO_SALDO);

        this.actualizarSaldoMinimo(montoFinal);

        vehiculo.getTransitos().add(transito);
        this.getTransitos().add(transito);
        avisar(Eventos.NUEVO_TRANSITO);
        Fachada.getInstancia().avisar(Fachada.Eventos.NUEVO_TRANSITO);

        if (!penalizado && !deshabilitado && !suspendido) {
            Notificacion n = new Notificacion(fecha,
                    "Pasaste por el puesto " + puesto.getNombre() + " con el vehículo " + vehiculo.getMatricula(),
                    false, this);

            n.validar();

            this.generarNotificacion(n);

        }

        if (deshabilitado) {
            Notificacion n = new Notificacion(fecha,
                    "El propietario del vehículo está deshabilitado, no puede realizar tránsitos", false, this);

            n.validar();

            this.generarNotificacion(n);

            this.getTransitos().remove(transito);
            this.actualizarSaldo(-montoFinal);

        }

        if (suspendido) {
            Notificacion n = new Notificacion(fecha,
                    "El propietario del vehículo está suspendido, no puede realizar tránsitos", false, this);

            n.validar();

            this.generarNotificacion(n);
            this.getTransitos().remove(transito);
            this.actualizarSaldo(-montoFinal);

        }

        return transito;
    }

    public void generarNotificacion(Notificacion notificacion) {
        this.getNotificaciones().add(notificacion);
        avisar(Eventos.NUEVA_NOTIFICACION);
        Fachada.getInstancia().avisar(Fachada.Eventos.NUEVA_NOTIFICACION);
    }

    public void marcarLeidasNotificaciones() {

        for (Notificacion notificacion : notificaciones) {
            notificacion.setLeida(true);

        }
    }

    public void eliminarNotificacionesLeidas() {
        notificaciones.removeIf(Notificacion::getLeida);
    }

    @Override
public void validar() throws PeajeException {

    super.validar();

    if (saldoActual < 0) {
        throw new PeajeException("El saldo actual no puede ser negativo");
    }
    if (saldoMinimo < 0) {
        throw new PeajeException("El saldo mínimo no puede ser negativo");
    }

    if (estado == null) {
        throw new PeajeException("El estado no puede ser nulo");
    }
    estado.validar();

}


}
