package oblig.diseno.diemau.peajes.modelo;

public class EstadoDeshabilitado extends Estado {

    public EstadoDeshabilitado() {
        super("Deshabilitado");
    }

    @Override
    public boolean puedeLoguearse(Propietario propietario) {
        return false;
    }

    @Override
    public void registrarNotificacion(Propietario propietario) throws PeajeException {
        throw new PeajeException("No se pueden registrar notificaciones en estado Deshabilitado");

    }

    @Override
    public void registrarTransito(Propietario propietario) throws PeajeException {
        throw new PeajeException("“El propietario del vehículo está deshabilitado, no puede realizar tránsitos");

    }

    @Override
    public void asignarBonificacion(Propietario propietario) throws PeajeException {
        throw new PeajeException("No se pueden asignar bonificaciones en estado Deshabilitado.");

    }

    @Override
    public void aplciarBonificacion(Propietario propietario) throws PeajeException {
        throw new PeajeException("No se pueden aplicar bonificaciones en estado Deshabilitado.");

    }
}
