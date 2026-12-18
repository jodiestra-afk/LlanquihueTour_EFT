package data;
import interfaces.Registrable;
import model.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorGuias {

    public static List<Registrable> cargarDesdeArchivo(String rutaArchivo) {

        List<Registrable> lista = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numlinea = 0;

            while ((linea = bufferedReader.readLine()) != null) {
                numlinea++;
                if (linea.trim().isEmpty())
                    continue;

                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    try {
                        String nombre = partes[0].trim();
                        String especialidad = partes[1].trim();
                        String modelo = partes[2].trim();
                        int capacidad = Integer.parseInt(partes[3].trim());
                        String lugarHistorico = partes[4].trim();

                        // Crear los tres objetos
                        Guia guia = new Guia(nombre, especialidad);
                        Vehiculo vehiculo = new Vehiculo(modelo, capacidad);
                        ExcursionCultural excursionCultural = new ExcursionCultural(lugarHistorico);

                        // Agregar los objetos a la lista
                        lista.add(guia);
                        lista.add(vehiculo);
                        lista.add(excursionCultural);

                    } catch (NumberFormatException e) {
                        System.out.println("Error en la linea " +numlinea+ ": la capacidad debe ser numerica");
                    }
                } else {
                    System.out.println("Error en la linea " +numlinea+ ": cantidad de datos incorrectos");
                }
            } int totalRegistros = lista.size() /3;
            System.out.println("Exito: Cargado exitosamente " +totalRegistros+ " registros");
        } catch (IOException e) {
            System.out.println("Error al ingresar el archivo " +rutaArchivo+ ": " + e.getMessage());
        }
        return lista;
    }
}