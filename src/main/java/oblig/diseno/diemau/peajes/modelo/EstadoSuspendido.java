package oblig.diseno.diemau.peajes.modelo;

public class EstadoSuspendido extends Estado {

    public EstadoSuspendido() {
        super("Suspendido");
    }

    @Override
    public boolean puedeLoguearse(Propietario propietario) {
        return true;
    }

    @Override
    public void registrarNotificacion(Propietario propietario) {
        // se puede

    }

    @Override
    public void registrarTransito(Propietario propietario) throws PeajeException {
        throw new PeajeException("El propietario del vehículo está suspendido, no puede realizar tránsitos");

    }

    @Override
    public void asignarBonificacion(Propietario propietario) {
        // se puede asignar mas no aplicar ya que no se puede registrar un transito

    }

    @Override
    public void aplciarBonificacion(Propietario propietario) throws PeajeException {
        throw new PeajeException("No se pueden aplicar bonificaciones en estado Suspendido");
    }
}
