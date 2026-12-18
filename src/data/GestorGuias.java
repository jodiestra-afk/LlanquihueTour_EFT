package data;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import interfaces.Registrable;
import model.*;

public class GestorGuias {

    private List<Registrable> registros;

    public GestorGuias() {
        this.registros = new ArrayList<>();
    }

    // Establecer la lista de registros
    public void setRegistros(List<Registrable> registros) {
        this.registros = registros;
    }

    // Obtener la lista de registros
    public List<Registrable> getRegistros() {
        return registros;
    }

    // Agregar objetos a la lista
    public void agregar(Registrable item) {
        registros.add(Objects.requireNonNull(item, "El registro no puede ser nulo"));
    }

    // Mostrar todos los registros
    public void mostrarTodos() {
        if (registros.isEmpty()) {
            System.out.println("No hay registros ingresados");
            return;
        }
        for (int i = 0; i < registros.size(); i += 3) {
            if (i + 2 < registros.size()) {
                System.out.println
                        (registros.get(i).mostrarResumen()
                                +registros.get(i + 1).mostrarResumen()
                                +registros.get(i + 2).mostrarResumen());
            }
        }
    }

    //Filtro de busqueda por Cantidad de Pasajeros
    public List<String> buscarPorNdePasajeros(int capacidad) {
        List<String> resultados = new ArrayList<>();
        for (int i = 0; i + 2 < registros.size(); i += 3) {
            Registrable guia = registros.get(i);
            Registrable vehiculo = registros.get(i + 1);
            Registrable excursion = registros.get(i + 2);
            if (vehiculo instanceof Vehiculo) {
                Vehiculo v = (Vehiculo) vehiculo;
                if (v.getCapacidad() == capacidad) {
                    resultados.add(guia.mostrarResumen() + ", " +
                            v.mostrarResumen() + ", " +
                            excursion.mostrarResumen());
                }
            }
        }
        return resultados;
    }

    // Generar resumen y contar los diferentes tipos
    public String generarResumen() {
        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantExcursiones = 0;
        for (Registrable item : registros) {
            if (item instanceof Vehiculo) {
                cantVehiculos++;
            } else if (item instanceof Guia) {
                cantGuias++;
            } else if (item instanceof ExcursionCultural) {
                cantExcursiones++;
            }
        }
        return "\n== RESUMEN DE REGISTROS ==\n"
                + "Guias registrados: " + cantGuias
                + "\nVehiculos registrados: " + cantVehiculos
                + "\nExcursiones registradas: " + cantExcursiones;
    }
}