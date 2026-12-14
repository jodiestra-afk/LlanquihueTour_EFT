Evaluación Sumativa 3

👤 Autor del proyecto:

Nombre completo: Joseph Diestra Arroyo

Carrera: Analista Programador

Sede: Campus Online

📘 Descripción general del sistema:

En el programa Llanquihue Tour de esta semana, creamos 3 paquetes (ui, data y model). Cada uno con sus respectivas clases. En el paquete ui, está la clase principal: "Main", en ella es donde ejecutaremos mediante una interfaz visual simple. En el paquete data está la clase que se encarga del trabajo pesado: "GestorRegistro". Y por finalizar esta el paquete model, en ella están las clases: ExcursionCultural, Guia, Registro, Vehiculo y la interface Registrable.
Todo esto con el objetivo de proveer a la empresa la implementación digital de sus distintos servicios.

🧱 Estructura general del proyecto:

📁 src/

├── ui/ # Clase Main.

├── data/ # Clase de GestorServicios

├── model/ # Clases de dominio: Registrable(interface), Registro, Guía, Vehículo y ExcursionCultural.

⚙️ Instrucciones:

1. Creamos 3 paquetes en el Source:

2. La super-clase es Registro, y las subclases son: Guia, Vehiculo y ExcursionCultural.
  
4. También creamos la Interface: Registrable. Todas las demás clases en el paquete implementan la Interface mediante la herencia de la superclase Registro.

5. En la clase GestorRegistro tenemos las listas y el "instance of" solicitado. 

6. Por otro parte, en la clase Main ejecutamos el proyecto mediante la interfaz visual simple JOptionPane.

7. Al darle ejecutar, nos aparece en pantalla, un cuadro donde ingresaremos de manera consecutiva: 1. El nombre y la especialidad del Guia turistico. 2. El modelo y la capacidad de pasajeros del vehiculo . 3. El lugar turistico.

8. Sin embargo, al no ingresar los datos o datos erróneos(especialmente en los apartados para el vehiculo) el programa nos arrojara mensajes de "Error" y no permitirá que avancemos con los demás items.

9. Y para finalizar, después de haber ingresados los datos, podremos ver el resultado final en un "Resumen", dado por el programa.
