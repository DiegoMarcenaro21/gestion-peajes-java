package oblig.diseno.diemau.peajes.modelo;

import java.util.ArrayList;

public class Vehiculo {

    private String matricula;
    private String modelo;
    private String color;
    private Categoria categoria;
    private Propietario propietario;
    private ArrayList<Transito> transitos;

    public Vehiculo(String matricula, String modelo, String color, Categoria categoria, Propietario propietario) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.categoria = categoria;
        this.propietario = propietario;
        this.transitos = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public ArrayList<Transito> getTransitos() {
        return transitos;
    }

    public void validar() throws PeajeException {
        if (matricula == null || matricula.trim().isEmpty()) {
            throw new PeajeException("La matrícula no puede estar vacía");
        }
        
        if (!matricula.matches("[A-Z]{3} \\d{4}")) {
            throw new PeajeException("La matrícula debe tener el formato AAA 1234");
        }

        if (modelo == null || modelo.trim().isEmpty()) {
            throw new PeajeException("El modelo no puede estar vacío");
        }
        if (color == null || color.trim().isEmpty()) {
            throw new PeajeException("El color no puede estar vacío");
        }
        if (categoria == null) {
            throw new PeajeException("La categoría no puede ser nula");
        }
        if (propietario == null) {
            throw new PeajeException("El propietario no puede ser nulo");
        }
    }

}
