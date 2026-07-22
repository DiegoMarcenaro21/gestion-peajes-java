package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;

public class Frecuente extends Bonificacion {

    public Frecuente(String nombre) {
        super(nombre);
    }

    @Override
    public double montoBonificado(double montoBase, Transito transito, Asignacion asignacion) throws PeajeException {

        Propietario propietario = transito.getPropietario();
        LocalDateTime fecha = transito.getFechaTransito();
        Vehiculo vehiculo = transito.getVehiculo();
        Puesto puesto = transito.getPuesto();

        int cantidadTransitosHoy = 0;

        for (Transito t : propietario.getTransitos()) {
            if (t.getPuesto().equals(puesto)
                    && t.getVehiculo().getMatricula().equals(vehiculo.getMatricula())
                    && t.getFechaTransito().toLocalDate().isEqual(fecha.toLocalDate())) {
                cantidadTransitosHoy++;
            }
        }

        if (cantidadTransitosHoy >= 1) {
            return montoBase * 0.5;
        } else {
            return 0;
        }
    }

}
