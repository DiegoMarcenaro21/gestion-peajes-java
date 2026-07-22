package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class SistemaBonificaciones {

    private ArrayList<Bonificacion> bonificacionesDefinidas = new ArrayList<>();
    private ArrayList<Asignacion> asignaciones = new ArrayList<>();
    private static SistemaBonificaciones instancia;

    private SistemaBonificaciones() {
    }

    public static SistemaBonificaciones getInstancia() {
        if (instancia == null) {
            instancia = new SistemaBonificaciones();
        }
        return instancia;
    }

    public Bonificacion registrarBonificacion(String nombre) throws PeajeException {
        Bonificacion nuevaBonificacion;

        switch (nombre.trim().toLowerCase()) {
            case "exonerado":
                nuevaBonificacion = new Exonerado(nombre);
                break;
            case "frecuente":
                nuevaBonificacion = new Frecuente(nombre);
                break;
            case "trabajador":
                nuevaBonificacion = new Trabajador(nombre);
                break;
            default:
                throw new PeajeException("Tipo de bonificación desconocido: " + nombre);
        }

        for (Bonificacion b : bonificacionesDefinidas) {
            if (b.equals(nuevaBonificacion)) {
                throw new PeajeException("Ya existe una bonificación con el nombre: " + nombre);
            }
        }

        bonificacionesDefinidas.add(nuevaBonificacion);
        return nuevaBonificacion;
    }

    public ArrayList<Bonificacion> obtenerBonificaciones() {
        return bonificacionesDefinidas;
    }

    public Bonificacion buscarBonificacion(String nombre) throws PeajeException {
        for (Bonificacion bonificacion : bonificacionesDefinidas) {
            if (bonificacion.getNombre().equals(nombre)) {
                return bonificacion;
            }
        }
        throw new PeajeException("Bonificación no encontrada");
    }

}
