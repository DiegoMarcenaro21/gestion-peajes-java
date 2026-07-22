package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class Categoria {

    private String nombre;
    private ArrayList<Tarifa> tarifas;
    private ArrayList<Vehiculo> vehiculos;

    public Categoria(String nombre) {
        this.nombre = nombre;
        this.tarifas = new ArrayList<>();
        this.vehiculos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Tarifa> getTarifas() {
        return tarifas;
    }

    public ArrayList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void validar() throws PeajeException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new PeajeException("El nombre de la categoría no puede estar vacío");
        }

    }

}
