package oblig.diseno.diemau.peajes.modelo;

public abstract class Estado {

    private String nombre;

    public Estado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void validar() throws PeajeException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new PeajeException("El nombre del estado no puede estar vacío");
        }
    }

    public abstract boolean puedeLoguearse(Propietario propietario);

    public abstract void registrarTransito(Propietario propietario) throws PeajeException;

    public abstract void asignarBonificacion(Propietario propietario) throws PeajeException;

    public abstract void aplciarBonificacion(Propietario propietario) throws PeajeException;

    public abstract void registrarNotificacion(Propietario propietario) throws PeajeException;
}
