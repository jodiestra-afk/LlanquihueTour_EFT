package app;
import data.GestorGuias;
import data.LectorGuias;
import interfaces.Registrable;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("       REGISTRO TURISTICO         ");
        System.out.println("=================================\n");

        GestorGuias gestor = new GestorGuias();
        // Ruta del archivo de texto
        String rutaArchivo = "src/resources/archivo.txt";

        // Cargar registros desde el archivo
        System.out.println("-- REGISTROS EXISTENTES --");
        List<Registrable> registros = LectorGuias.cargarDesdeArchivo(rutaArchivo);

        // Establecer la lista en el gestor
        gestor.setRegistros(registros);

        // Mostrar todos los registros
        System.out.println("\n-- LISTA COMPLETA DE REGISTROS --");
        gestor.mostrarTodos();

        // Filtro por capacidad de pasajeros
        int capacidad = 20;
        System.out.println("\n-- VEHICULOS FILTRADOS (CAPACIDAD: " + capacidad + " PASAJEROS) --");
        List<String> resultados = gestor.buscarPorNdePasajeros(capacidad);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron registros.");
        } else {
            for (String resultado : resultados) {
                System.out.println(resultado);
            }
        }

        // Mostrar resumen general
        System.out.println(gestor.generarResumen());
    }
}