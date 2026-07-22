package oblig.diseno.diemau.peajes.modelo;

public class EstadoHabilitado extends Estado {

    public EstadoHabilitado() {
        super("Habilitado");
    }

    @Override
    public boolean puedeLoguearse(Propietario propietario) {
        return true;
    }

    @Override
    public void registrarNotificacion(Propietario propietario) {
        // se permiten notificaciones en estado Habilitado

    }

    @Override
    public void registrarTransito(Propietario propietario) {
        // No se realizan acciones adicionales al registrar un tránsito en estado Habilitado
    }

    @Override
    public void asignarBonificacion(Propietario propietario) {
        // Se permiten bonificaciones en estado Habilitado

    }

    @Override
    public void aplciarBonificacion(Propietario propietario) {
        // Se permiten bonificaciones en estado Habilitado

    }
}
