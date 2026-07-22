package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class SistemaAdministradores {

    private ArrayList<Administrador> administradores = new ArrayList<>();
    private static SistemaAdministradores instancia;

    private SistemaAdministradores() {
    }

    public static SistemaAdministradores getInstancia() {
        if (instancia == null) {
            instancia = new SistemaAdministradores();
        }
        return instancia;
    }

    private Usuario login(String cedula, String contrasena, ArrayList lista) {
        Usuario usuario;

        for (Object obj : lista) {
            usuario = (Usuario) obj;
            if (usuario.getCedula().equals(cedula) && usuario.getContrasena().equals(contrasena)) {
                return usuario;
            }
        }

        return null;
    }

    public Administrador logInAdministrador(String cedula, String contrasena) throws PeajeException {
        Administrador administrador = (Administrador) login(cedula, contrasena, administradores);
        if (administrador != null) {
            return administrador;
        }
        throw new PeajeException("Acceso denegado");
    }

    public void logOutAdministrador(Administrador administrador) throws PeajeException {
     
        if(administrador == null){
            throw new PeajeException("No hay administrador logueado");    
        }
    }

    public void registrarAdministrador(String nombre, String apellido, String contrasena, String cedula)
            throws PeajeException {
        Administrador administrador = new Administrador(nombre, apellido, contrasena, cedula);
        administrador.validar();
        administradores.add(administrador);
    }

    public Administrador buscarAdministrador(String cedula) throws PeajeException {
        for (Administrador administrador : administradores) {
            if (administrador.getCedula().equals(cedula)) {
                return administrador;
            }
        }

        throw new PeajeException("Administrador no encontrado");
    }
}
