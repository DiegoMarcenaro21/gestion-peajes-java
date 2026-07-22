package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public abstract class Bonificacion {

    private String nombre;
    private ArrayList<Transito> transitos;

    public Bonificacion(String nombre) {
        this.nombre = nombre;
        this.transitos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Transito> getTransitos() {
        return transitos;
    }

    public void validar() throws PeajeException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new PeajeException("El nombre de la bonificación no puede estar vacío");
        }

    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Bonificacion that = (Bonificacion) obj;
        return nombre.equals(that.nombre);
    }

    public abstract double montoBonificado(double montoBase, Transito transito, Asignacion asignacion) throws PeajeException;
}
