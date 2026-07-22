package oblig.diseno.diemau.peajes.modelo;

import observador.Observable;

public abstract class Usuario extends Observable {
    private String nombre;
    private String apellido;
    private String contrasena;
    private String cedula;

    public Usuario(String nombre, String apellido, String contrasena, String cedula) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.contrasena = contrasena;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getContrasena() {
        return contrasena;
    }

    public String getCedula() {
        return cedula;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Apellido: " + apellido + ", Cédula: " + cedula;
    }

    public void validar() throws PeajeException {
    if (nombre == null || nombre.trim().isEmpty()) {
        throw new PeajeException("El nombre no puede estar vacío");
    }

    if (apellido == null || apellido.trim().isEmpty()) {
        throw new PeajeException("El apellido no puede estar vacío");
    }

    if (contrasena == null || contrasena.trim().isEmpty()) {
        throw new PeajeException("La contraseña no puede estar vacía");
    }

    if (cedula == null || cedula.trim().isEmpty()) {
        throw new PeajeException("La cédula no puede estar vacía");
    }

    if (!cedula.matches("\\d{6,10}")) {
        throw new PeajeException("La cédula debe contener solo números y tener entre 6 y 10 dígitos");
    }
}

}
