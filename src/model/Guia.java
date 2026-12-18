package model;

public class Guia extends Registro{

    private String nombre;
    private String especialidad;

    public Guia() {
    }

    public Guia(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    //Sobreescritura del Metodo mostrarResumen
    @Override
    public String mostrarResumen() {
        return "Nombre del Guia: " +nombre+ " | Especialidad: " +especialidad;
    }
}