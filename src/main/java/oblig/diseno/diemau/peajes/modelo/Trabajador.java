package oblig.diseno.diemau.peajes.modelo;

import java.time.LocalDateTime;

public class Trabajador extends Bonificacion {

    public Trabajador(String nombre) {
        super(nombre);
    }

    @Override
    public double montoBonificado(double montoBase, Transito transito, Asignacion asignacion) throws PeajeException {
        if (!transito.getPuesto().equals(asignacion.getPuesto())) {
            return 0.0;
        }

        LocalDateTime fecha = transito.getFechaTransito();
        int diaSemana = fecha.getDayOfWeek().getValue();
        boolean esDiaSemana = diaSemana >= 1 && diaSemana <= 5;

        if (esDiaSemana) {
            return montoBase * 0.80;
        }

        return 0.0;
    }

}
