package service;

import model.Persona;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Clase de servicio que encapsula la lógica de negocio.
 * Administra la colección de datos de la agencia.
 */
public class LlanquihueTourService {
    
    // Colección principal para almacenar los registros de guías y proveedores
    private List<Persona> registros;

    public LlanquihueTourService() {
        this.registros = new ArrayList<>();
    }

    // Inyecta la lista de datos previamente cargada
    public void setRegistros(List<Persona> registros) {
        if (registros != null) {
            this.registros = registros;
        }
    }

    /**
     * Muestra en consola todos los registros utilizando una expresión lambda.
     */
    public void mostrarTodos() {
        if (registros.isEmpty()) {
            System.out.println("No hay registros en el sistema.");
            return;
        }
        
        System.out.println("--- Listado General ---");
        // Uso de forEach con referencia a método (Method Reference) para código más limpio
        registros.forEach(System.out::println);
    }

    /**
     * Busca una persona exacta por su RUT utilizando la API de Streams.
     * @param rut El RUT a buscar.
     */
    public void buscarPorRut(String rut) {
        try {
            // Validación inicial de datos
            if (rut == null || rut.trim().isEmpty()) {
                throw new IllegalArgumentException("El RUT ingresado está vacío.");
            }

            // Uso de Java Streams para filtrar la búsqueda
            Optional<Persona> resultado = registros.stream()
                .filter(p -> p.getRut().equalsIgnoreCase(rut.trim()))
                .findFirst();

            // Verificamos si se encontró mediante isPresent()
            if (resultado.isPresent()) {
                System.out.println("✓ Registro encontrado: ");
                System.out.println(resultado.get());
            } else {
                System.out.println("x No existe un registro asociado al RUT: " + rut);
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Error de entrada: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado en la búsqueda: " + e.getMessage());
        }
    }
}
