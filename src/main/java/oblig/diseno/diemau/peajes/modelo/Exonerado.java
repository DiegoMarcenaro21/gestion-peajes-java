package oblig.diseno.diemau.peajes.modelo;

public class Exonerado extends Bonificacion {

    public Exonerado(String nombre) {
        super(nombre);
    }

    @Override
    public double montoBonificado(double montoBase, Transito transito, Asignacion asignacion) throws PeajeException {
        if (transito.getPuesto().equals(asignacion.getPuesto())) {
            return montoBase;
        } else {
            return 0.0;
        }
    }

}
