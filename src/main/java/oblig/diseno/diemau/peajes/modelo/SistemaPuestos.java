package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class SistemaPuestos {

    private ArrayList<Puesto> puestos = new ArrayList<>();
    private static SistemaPuestos instancia;

    private SistemaPuestos() {
    }

    public static SistemaPuestos getInstancia() {
        if (instancia == null) {
            instancia = new SistemaPuestos();
        }
        return instancia;
    }

    public Puesto registrarPuesto(String nombre, String direccion) throws PeajeException {

        Puesto puesto = new Puesto(nombre, direccion);
        puesto.validar();
        puestos.add(puesto);
        return puesto;
    }

    public ArrayList<Puesto> obtenerPuestos() {
        return puestos;
    }

    public Puesto buscarPuesto(String nombrePuesto) throws PeajeException {
        for (Puesto puesto : puestos) {
            if (puesto.getNombre().equals(nombrePuesto)) {
                return puesto;
            }
        }
        throw new PeajeException("Puesto no encontrado");
    }

    public ArrayList<Tarifa> obtenerTarifas(Puesto puesto) {
        return new ArrayList<>(puesto.getTarifas());
    }

    public Tarifa registrarTarifa(float monto, Categoria categoria, Puesto puesto) throws PeajeException {
        Tarifa tarifa = new Tarifa(monto, categoria, puesto);
        tarifa.validar();
        puesto.getTarifas().add(tarifa);

        return tarifa;
    }



}
