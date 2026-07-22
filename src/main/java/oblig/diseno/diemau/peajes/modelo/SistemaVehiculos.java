package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class SistemaVehiculos {

    private static SistemaVehiculos instancia;
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    private ArrayList<Categoria> categorias = new ArrayList<>();

    private SistemaVehiculos() {
    }

    public static SistemaVehiculos getInstancia() {
        if (instancia == null) {
            instancia = new SistemaVehiculos();
        }
        return instancia;
    }

    public Vehiculo registrarVehiculo(String matricula, String modelo, String color, Categoria categoria,
            Propietario propietario) throws PeajeException {

        Vehiculo vehiculo = new Vehiculo(matricula, modelo, color, categoria, propietario);
        vehiculo.validar();
        vehiculos.add(vehiculo);
        propietario.getVehiculos().add(vehiculo);

        return vehiculo;
    }

    public ArrayList<Vehiculo> obtenerVehiculos(Propietario propietario) {
        ArrayList<Vehiculo> vehiculosPropietario = new ArrayList<>();
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getPropietario().equals(propietario)) {
                vehiculosPropietario.add(vehiculo);
            }
        }
        return vehiculosPropietario;
    }

    public Vehiculo buscarVehiculo(String matricula) throws PeajeException {
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.getMatricula().equals(matricula)) {
                return vehiculo;
            }
        }
        throw new PeajeException("Vehículo no encontrado");
    }

    public void registrarCategoriaVehiculo(String nombre) throws PeajeException {
        for (Categoria c : categorias) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                throw new PeajeException("Ya existe una categoría con ese nombre.");
            }
        }
        Categoria categoria = new Categoria(nombre);
        categoria.validar();
        categorias.add(categoria);
    }

    public ArrayList<Categoria> obtenerCategorias() {
        return categorias;
    }

    public Categoria buscarCategoria(String nombreCategoria) throws PeajeException {
        for (Categoria categoria : categorias) {
            if (categoria.getNombre().equalsIgnoreCase(nombreCategoria)) {
                return categoria;
            }
        }
        throw new PeajeException("Categoría no encontrada");
    }

}
