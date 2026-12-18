package model;

public class Vehiculo extends Registro {

    private String modelo;
    private int capacidad;

    public Vehiculo() {
    }

    public Vehiculo(String modelo, int capacidad) {
        this.modelo = modelo;
        this.capacidad = capacidad;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    //Sobreescritura del Metodo mostrarResumen
    @Override
    public String mostrarResumen() {
        return "| Modelo del Vehiculo: " +modelo+ " | Capacidad: " +capacidad+ " pasajeros ";
    }
}