# Llanquihue Tour App

## Descripción del Sistema
Llanquihue Tour App es un sistema de gestión de personas vinculadas a las operaciones turísticas de la agencia Llanquihue Tour, ubicada en la Región de Los Lagos. Permite organizar de manera modular a los guías turísticos y proveedores de servicios, integrando características de lectura de datos externos mediante archivos CSV y ofreciendo herramientas de listado y filtrado.

## Estructura del Proyecto
El proyecto está dividido en los siguientes paquetes funcionales:
- **`model`**: Contiene las clases de dominio que representan a las entidades del sistema (`Persona`, `Guia`, `Proveedor`, `Contacto`). Utiliza composición y herencia.
- **`service`**: Contiene la clase `LlanquihueTourService`, la cual se encarga de la lógica de negocio, como la administración de colecciones y búsqueda de registros.
- **`util`**: Contiene la clase `DataLoader`, dedicada a leer y extraer datos desde archivos externos (`data/datos.csv`).
- **`app`**: Contiene la clase `Main` que sirve como punto de entrada de la aplicación y gestiona el menú interactivo en consola.

## Instrucciones de Ejecución
1. Clona este repositorio o descarga el código fuente.
2. Abre el proyecto en tu entorno de desarrollo favorito (por ejemplo, IntelliJ IDEA, Eclipse o VSCode).
3. Verifica que la carpeta `data` contenga el archivo `datos.csv` y esté en el directorio raíz del proyecto.
4. Navega hasta el paquete `app` y ejecuta la clase `Main`.
5. Interactúa con el menú utilizando la consola (por ejemplo, seleccionando la opción 1 para visualizar los datos cargados o la 2 para buscar por RUT).
