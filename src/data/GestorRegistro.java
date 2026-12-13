package data;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import model.*;

public class GestorRegistro {

    //Declaramos la lista "registros"
    private  List<Registrable> registros;

    public GestorRegistro() {
        this.registros = new ArrayList<>();
    }

    //Metodo "agregar" agregamos objetos a la lista
    public void agregar(Registrable item){
        registros.add(Objects.requireNonNull(item, "El registro no puede ser nulo"));
    }

    //Este metodo nos da el resumen con todos los datos ingresados
    public String generarResumen() {
        //Con el StringBuilder creamos el encabezado del resumen
        StringBuilder sb = new StringBuilder("==DATOS REGISTRADOS==\n\n");
        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantExcursiones = 0;

        //Con el ciclo for recorremos los objetos almacenados en la lista
        for (Registrable item : registros) {
            sb.append(item.mostrarResumen()).append("\n");

            if (item instanceof Vehiculo) {
                cantVehiculos++;
            } else if (item instanceof Guia) {
                cantGuias++;
            } else if (item instanceof ExcursionCultural) {
                cantExcursiones++;
            }
        }

        //Muestra la cantidad de objetos en el resumen del registro
        sb.append("\nGuias Solicitados: ").append(cantGuias);
        sb.append("\nVehiculos en Operación: ").append(cantVehiculos);
        sb.append("\nExcursiones Registradas: ").append(cantExcursiones);

        return sb.toString();
    }
}