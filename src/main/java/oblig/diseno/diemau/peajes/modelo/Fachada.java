package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;

import observador.Observable;

public class Fachada extends Observable {

    public enum Eventos {
        CAMBIO_SALDO, NUEVA_NOTIFICACION, NUEVO_TRANSITO, BONIFICACION_ASIGNADA, NUEVO_VEHICULO, CAMBIO_ESTADO
    };

    private SistemaAdministradores sistemaAdministradores = SistemaAdministradores.getInstancia();
    private SistemaBonificaciones sistemaBonificaciones = SistemaBonificaciones.getInstancia();
    private SistemaPropietarios sistemaPropietarios = SistemaPropietarios.getInstancia();
    private SistemaPuestos sistemaPuestos = SistemaPuestos.getInstancia();
    private SistemaVehiculos sistemaVehiculos = SistemaVehiculos.getInstancia();

    private static Fachada instancia = new Fachada();

    public static Fachada getInstancia() {
        return instancia;
    }

    private Fachada() {
    }

    public Administrador logInAdministrador(String cedula, String contrasena) throws PeajeException {
        return sistemaAdministradores.logInAdministrador(cedula, contrasena);
    }

    public Propietario logInPropietario(String cedula, String contrasena) throws PeajeException {
        return sistemaPropietarios.logInPropietario(cedula, contrasena);
    }

    public void logOutAdministrador(Administrador a) throws PeajeException {
        sistemaAdministradores.logOutAdministrador(a);
    }

    public void logOutPropietario(Propietario p) throws PeajeException {
        sistemaPropietarios.logOutPropietario(p);
    }

    public Estado cambiarEstadoPropietario(Propietario propietario, Estado nuevoEstado) throws PeajeException{
        return sistemaPropietarios.cambiarEstadoPropietario(propietario, nuevoEstado);
    }

    public Bonificacion registrarBonificacion(String nombre) throws PeajeException {
        return sistemaBonificaciones.registrarBonificacion(nombre);
    }

    public Bonificacion buscarBonificacion(String nombreBonificacion) throws PeajeException {
        return sistemaBonificaciones.buscarBonificacion(nombreBonificacion);
    }

    public Asignacion asignarBonificacionPropietario(Propietario propietario, Bonificacion bonificacion, Puesto puesto) throws PeajeException {
        return sistemaPropietarios.asignarBonificacion(propietario, bonificacion, puesto);
        
    }

    public Transito registrarTransito(String matricula, Puesto puesto, LocalDateTime fecha) throws PeajeException {
        return sistemaPropietarios.registrarTransito(matricula, puesto, fecha);
    }

    public Propietario buscarPropietarioPorCedula(String cedula) throws PeajeException {
        return sistemaPropietarios.buscarPropietarioPorCedula(cedula);
    }

    public ArrayList<Puesto> obtenerPuestos() {
        return sistemaPuestos.obtenerPuestos();
    }

    public ArrayList<Tarifa> obtenerTarifasPuesto(Puesto puesto) {
        return sistemaPuestos.obtenerTarifas(puesto);
    }

    public Puesto buscarPuesto(String nombrePuesto) throws PeajeException {
        return sistemaPuestos.buscarPuesto(nombrePuesto);
    }

    public Vehiculo buscarVehiculo(String matricula) throws PeajeException {
        return sistemaVehiculos.buscarVehiculo(matricula);
    }

    public ArrayList<Estado> obtenerEstados() {
        return sistemaPropietarios.obtenerEstados();
    }

    public void registrarPropietario(String nombre, String apellido, String contrasena, String cedula,
            float saldoActual, float saldoMinimo, Estado estado) throws PeajeException {

        sistemaPropietarios.registrarPropietario(nombre, apellido, contrasena, cedula, saldoActual, saldoMinimo,
                estado);

    }

    public void registrarAdministrador(String nombre, String apellido, String contrasena, String cedula)
            throws PeajeException {
        sistemaAdministradores.registrarAdministrador(nombre, apellido, contrasena, cedula);
    }

    public Vehiculo registrarVehiculo(String matricula, String modelo, String color, Categoria categoria,
            Propietario propietario) throws PeajeException {
        return sistemaVehiculos.registrarVehiculo(matricula, modelo, color, categoria, propietario);
    }

    public Puesto registrarPuesto(String nombre, String ubicacion) throws PeajeException {
        return sistemaPuestos.registrarPuesto(nombre, ubicacion);
    }

    public Estado registrarEstado(String nombre) throws PeajeException {
        return sistemaPropietarios.registrarEstado(nombre);
    }

    public Tarifa registrarTarifa(float monto, Categoria categoria, Puesto puesto) throws PeajeException {
        return sistemaPuestos.registrarTarifa(monto, categoria, puesto);
    }

    public void registrarCategoria(String nombre) throws PeajeException {
        sistemaVehiculos.registrarCategoriaVehiculo(nombre);
    }

    public Categoria buscarCategoria(String nombreCategoria) throws PeajeException {
        return sistemaVehiculos.buscarCategoria(nombreCategoria);
    }

    public ArrayList<Bonificacion> obtenerBonificaciones() {
        return sistemaBonificaciones.obtenerBonificaciones();
    }

    public Estado buscarEstadoPorNombre(String nombreEstado) throws PeajeException {
        return sistemaPropietarios.buscarEstadoPorNombre(nombreEstado);
    }

}
