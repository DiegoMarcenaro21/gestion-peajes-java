package oblig.diseno.diemau.peajes.modelo;

public class DatosPrueba {

    public static void cargar() {
        Fachada fachada = Fachada.getInstancia();

        try {
            
            fachada.registrarPropietario("Usuario", "Propietario", "prop.123", "23456789", 2000, 500, new EstadoHabilitado());
            
            fachada.registrarAdministrador("Usuario", "Administrador", "admin.123", "12345678");
            
            fachada.registrarPuesto("Puesto 101", "Acceso Norte");
            fachada.registrarPuesto("Puesto 102", "Acceso Sur");
            fachada.registrarPuesto("Puesto 103", "Acceso Este");
            fachada.registrarPuesto("Puesto 104", "Acceso Oeste");
            
            fachada.registrarCategoria("A (Auto)");
            fachada.registrarCategoria("B (Camioneta)");
            fachada.registrarCategoria("C (Camión)");

            Propietario propietario = fachada.buscarPropietarioPorCedula("23456789");
            Categoria A = fachada.buscarCategoria("A (Auto)");
            Categoria B = fachada.buscarCategoria("B (Camioneta)");
            Categoria C = fachada.buscarCategoria("C (Camión)");
            Puesto norte = fachada.buscarPuesto("Puesto 101");
            Puesto sur = fachada.buscarPuesto("Puesto 102");
            Puesto este = fachada.buscarPuesto("Puesto 103");
            Puesto oeste = fachada.buscarPuesto("Puesto 104");

            fachada.registrarVehiculo("SCN 1234", "Volkswagen Golf GTI", "Negro", A, propietario);

            fachada.registrarTarifa(120, A, norte);
            fachada.registrarTarifa(180, B, norte);
            fachada.registrarTarifa(280, C, norte);

            fachada.registrarTarifa(120, A, sur);
            fachada.registrarTarifa(180, B, sur);
            fachada.registrarTarifa(280, C, sur);

            fachada.registrarTarifa(120, A, este);
            fachada.registrarTarifa(180, B, este);
            fachada.registrarTarifa(280, C, este);

            fachada.registrarTarifa(120, A, oeste);
            fachada.registrarTarifa(180, B, oeste);
            fachada.registrarTarifa(280, C, oeste);

            fachada.registrarBonificacion("Exonerado");
            fachada.registrarBonificacion("Frecuente");
            fachada.registrarBonificacion("Trabajador");

            fachada.registrarEstado("Habilitado");
            fachada.registrarEstado("Deshabilitado");
            fachada.registrarEstado("Penalizado");
            fachada.registrarEstado("Suspendido");

        } catch (PeajeException e) {
            System.out.println("Error:" + e.getMessage());
        }
    }

}
