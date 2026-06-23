package util;

import model.Contacto;
import model.Guia;
import model.Persona;
import model.Proveedor;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase utilitaria encargada de la persistencia y lectura de datos.
 */
public class DataLoader {

    /**
     * Carga registros desde un archivo CSV utilizando Java NIO y Streams.
     * @param rutaArchivo Ruta relativa o absoluta del archivo.
     * @return Lista de objetos de tipo Persona.
     */
    public static List<Persona> cargarDatos(String rutaArchivo) {
        List<Persona> listaPersonas = new ArrayList<>();

        try {
            // Se leen todas las líneas del archivo omitiendo la primera (el encabezado)
            List<String> lineas = Files.lines(Paths.get(rutaArchivo))
                                       .skip(1)
                                       .collect(Collectors.toList());

            for (String linea : lineas) {
                // Separar los valores por coma
                String[] datos = linea.split(",");
                
                // Validar que la línea tenga el formato esperado (6 columnas)
                if (datos.length >= 6) {
                    String tipo = datos[0].trim();
                    String rut = datos[1].trim();
                    String nombre = datos[2].trim();
                    String telefono = datos[3].trim();
                    String correo = datos[4].trim();
                    String especialidad = datos[5].trim(); // Puede ser idiomas o tipo de servicio

                    // Composición: Creamos el objeto Contacto primero
                    Contacto contacto = new Contacto(telefono, correo);

                    // Instanciamos el objeto según su tipo (Polimorfismo en la lista)
                    if (tipo.equalsIgnoreCase("Guia")) {
                        listaPersonas.add(new Guia(rut, nombre, contacto, especialidad));
                    } else if (tipo.equalsIgnoreCase("Proveedor")) {
                        listaPersonas.add(new Proveedor(rut, nombre, contacto, especialidad));
                    }
                }
            }
            System.out.println("-> Carga exitosa: Se encontraron " + listaPersonas.size() + " registros.\n");

        } catch (Exception e) {
            // Manejo genérico para problemas de I/O o de parseo
            System.err.println("Error crítico al cargar los datos: " + e.getMessage());
        }

        return listaPersonas;
    }
}
