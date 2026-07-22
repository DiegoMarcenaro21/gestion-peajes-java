package oblig.diseno.diemau.peajes.modelo;

public class EstadoPenalizado extends Estado {

    public EstadoPenalizado() {
        super("Penalizado");

    }

    @Override
    public boolean puedeLoguearse(Propietario propietario) {
        return true;
    }

    @Override
    public void registrarNotificacion(Propietario propietario) throws PeajeException {
        throw new PeajeException("No se pueden registrar notificaciones en estado Penalizado.");

    }

    @Override
    public void registrarTransito(Propietario propietario) {
        // puede registrar transito normalmente 
    }

    @Override
    public void asignarBonificacion(Propietario propietario) throws PeajeException {
        // se puede asignar bonificaciones pero no aplicarlas 

    }

    @Override
    public void aplciarBonificacion(Propietario propietario) throws PeajeException {
        throw new PeajeException("No se pueden aplicar bonificaciones en estado Penalizado.");

    }
}
