package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class Puesto {

    private String nombre;
    private String direccion;
    private ArrayList<Tarifa> tarifas;
    private ArrayList<Asignacion> asignaciones;

    public Puesto(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.tarifas = new ArrayList<>();
        this.asignaciones = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public ArrayList<Tarifa> getTarifas() {
        return tarifas;
    }

    public ArrayList<Asignacion> getAsignaciones() {
        return asignaciones;
    }

    public Tarifa buscarTarifaPorCategoriaVehiculo(Categoria categoria) {

        Tarifa tarifa = null;

        for (Tarifa t : tarifas) {
            if (t.getCategoria().equals(categoria)) {
                tarifa = t;
            }
        }

        return tarifa;
    }

    public String toString() {
        return "Puesto [nombre=" + nombre + ", direccion=" + direccion + "]";
    }

    public void validar() throws PeajeException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new PeajeException("El nombre del puesto no puede estar vacío");
        }

        if (direccion == null || direccion.trim().isEmpty()) {
            throw new PeajeException("La dirección del puesto no puede estar vacía");
        }

    }

}
