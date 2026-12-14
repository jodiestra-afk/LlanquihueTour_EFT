package ui;
import data.GestorRegistro;
import javax.swing.JOptionPane;
import model.*;

public class Main {
    public static void main(String[] args) {

        //Creamos el gestor
        GestorRegistro gestor = new GestorRegistro();

        //Ingreso de datos para una Guia mediante GUI
        while(true){
            String nombreGuia = JOptionPane.showInputDialog(null, "Ingrese nombre del Guia:"
                    , "Registro de Guia", JOptionPane.QUESTION_MESSAGE);
            String especialidad = JOptionPane.showInputDialog(null, "Ingrese especialidad del Guia:"
                    , "Registro de Guia:", JOptionPane.QUESTION_MESSAGE);

            //Validacion de datos
            if (nombreGuia != null && !nombreGuia.trim().isEmpty()
                    && especialidad != null && !especialidad.trim().isEmpty()) {
                gestor.agregar(new Guia(nombreGuia, especialidad));
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Debe ingresar el nombre y la especialidad del Guia"
                        , "Error de registro", JOptionPane.ERROR_MESSAGE);
            }
        }

        //Ingreso de datos para un Vehiculo mediante GUI
        while(true){
        String modelo = JOptionPane.showInputDialog(null, "Ingrese modelo del Vehiculo:"
                , "Registro de Vehiculo", JOptionPane.QUESTION_MESSAGE);
        String capTexto = JOptionPane.showInputDialog(null, "Ingrese capacidad de pasajeros:"
                , "Registro de Vehiculo", JOptionPane.QUESTION_MESSAGE);

        //Validacion de datos
        if (modelo != null && !modelo.trim().isEmpty() && capTexto != null && !capTexto.trim().isEmpty()) {
            try {
                int capacidad = Integer.parseInt(capTexto.trim());
                if (capacidad > 0) {
                    gestor.agregar(new Vehiculo(modelo, capacidad));
                }else {
                    JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor que cero"
                            ,"Error de registro",JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null
                        , "Capacidad invalida, no se registro el vehiculo"
                        , "Error de registro", JOptionPane.ERROR_MESSAGE);
            }
            break;
        } else {
            JOptionPane.showMessageDialog(null,
                    "Debe ingresar el modelo y la capacidad del vehiculo",
                    "Error de registro", JOptionPane.ERROR_MESSAGE);
        }
        }

        //Ingreso de datos del Lugar Turistico
        while(true) {
            String lugarHistorico = JOptionPane.showInputDialog(null, "Ingrese lugar de Destino"
                    , "Registro de Viaje", JOptionPane.QUESTION_MESSAGE);

            //Validacion de datos
            if (lugarHistorico != null && !lugarHistorico.trim().isEmpty()) {
                gestor.agregar(new ExcursionCultural(lugarHistorico));
                break;
            } else {
                JOptionPane.showMessageDialog(null, "No ingreso el recorrido a realizar"
                        , "Error de registro", JOptionPane.ERROR_MESSAGE);
            }
        }

        //Resumen completo
        JOptionPane.showMessageDialog(null, gestor.generarResumen()
                , "Llanquihue Tour - Resumen", JOptionPane.INFORMATION_MESSAGE);
    }
}