Evaluación Final Transversal

👤 Autor del proyecto:

Nombre completo: Joseph Diestra Arroyo

Carrera: Analista Programador

Sede: Campus Online

📘 Descripción general del sistema:

En el programa Llanquihue Tour de esta semana, creamos 5 paquetes (app, data, interfaces, model y resources). Cada uno con sus respectivas clases. En el paquete app, está la clase principal: "Main", en ella es donde ejecutaremos y mostraremos por consola. En el paquete data están las clases que se encargan del trabajo pesado: "GestorGuias" y "LectorGuias". En el paquete model están las clases: Registro, ExcursionCultural, Guia y Vehiculo. Tambien tenemos el paquete interfaces donde esta la interface Registrable. Y para finalizar con los paquetes, esta el ultimo llamado: Resources, en ella esta el archivo.txt que contiene nuestros guias, sus distintas caracteristicas y funciones.
Todo esto, con el proposito de digitalizar y optimizar los registros de los servicios de la empresa LlanquihueTour.

🧱 Estructura general del proyecto:

📁 src/

├── app/ # Clase Main.

├── data/ # Clases: GestorGuias, LectorGuias.

├── interfaces/ # Registrable.

├── model/ # Registro(clase-padre). Guía, Vehículo y ExcursionCultural son las Sub-clases.

├── resources/ # archivo.txt

⚙️ Instrucciones:

1. Creamos 5 paquetes en el Source:

2. La super-clase es Registro, y las subclases son: Guia, Vehiculo y ExcursionCultural.
  
4. También creamos la Interface: Registrable. Todas las demás clases en el paquete heredan la interface como resultado de que la clase Registro implementa la interface.

5. La clase GestorGuias funciona como el administrador central de datos.

6. La clase LectorGuias crea la ruta para llamar y lee el archivo.txt, el cual se encuentra en el paquete "resources".

7. Por otro parte, en la clase Main ejecutamos el proyecto mediante consola.

8. Finalmente, al ejecutar veremos en pantalla: Los registros existentes, La lista completa de Guias, El filtro de busqueda y El resumen de registros.
