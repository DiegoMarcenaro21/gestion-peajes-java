package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class Tarifa {

    private double monto;
    private Categoria categoria;
    private Puesto puesto;
    private boolean cobrada;
    private ArrayList<Transito> transitos;

    public Tarifa(double monto, Categoria categoria, Puesto puesto) {
        this.monto = monto;
        this.categoria = categoria;
        this.puesto = puesto;
        this.cobrada = false;
        this.transitos = new ArrayList<>();
    }

    public double getMonto() {
        return monto;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public boolean isCobrada() {
        return cobrada;
    }

    public ArrayList<Transito> getTransitos() {
        return transitos;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

    public void validar() throws PeajeException {
    if (monto <= 0) {
        throw new PeajeException("El monto de la tarifa debe ser mayor que cero");
    }

    if (categoria == null) {
        throw new PeajeException("La categoría no puede ser nula");
    }

    if (puesto == null) {
        throw new PeajeException("El puesto no puede ser nulo");
    }

}

}
