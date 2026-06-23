package app;

import model.Persona;
import service.LlanquihueTourService;
import util.DataLoader;

import java.util.List;
import java.util.Scanner;

/**
 * Punto de entrada de la aplicación Llanquihue Tour.
 * Implementa la interfaz de usuario por consola.
 */
public class Main {
    public static void main(String[] args) {
        // Inicializamos recursos
        Scanner scanner = new Scanner(System.in);
        LlanquihueTourService tourService = new LlanquihueTourService();
        
        System.out.println("=========================================");
        System.out.println("   Sistema de Gestión - Llanquihue Tour  ");
        System.out.println("=========================================");
        
        // Fase 1: Carga automática de datos desde el CSV
        String rutaArchivo = "data/datos.csv";
        List<Persona> datosCargados = DataLoader.cargarDatos(rutaArchivo);
        tourService.setRegistros(datosCargados);

        // Fase 2: Ciclo interactivo del menú principal
        boolean salir = false;
        
        while (!salir) {
            mostrarMenu();
            System.out.print("> Opción: ");

            try {
                // Se lee y parsea la entrada del usuario en una sola línea controlada
                int opcion = Integer.parseInt(scanner.nextLine().trim());

                switch (opcion) {
                    case 1:
                        tourService.mostrarTodos();
                        break;
                    case 2:
                        System.out.print("Ingrese el RUT de la persona (ej. 12345678-9): ");
                        String rutBuscado = scanner.nextLine();
                        tourService.buscarPorRut(rutBuscado);
                        break;
                    case 3:
                        System.out.println("\nFinalizando el sistema. ¡Hasta luego!");
                        salir = true;
                        break;
                    default:
                        System.out.println("! Opción inválida. Digite un número entre 1 y 3.");
                }
            } catch (NumberFormatException e) {
                // Atrapamos el error si el usuario ingresa texto en lugar de un número
                System.out.println("! Error: El formato ingresado no es válido. Debe ser numérico.");
            } catch (Exception e) {
                // Atrapamos errores generales no previstos en tiempo de ejecución
                System.out.println("! Error inesperado en el menú: " + e.getMessage());
            }
            
            System.out.println(); // Espaciado visual
        }

        // Cierre responsable de recursos (Scanner)
        scanner.close();
    }

    /**
     * Muestra las opciones disponibles para el usuario.
     */
    private static void mostrarMenu() {
        System.out.println("-------------- MENÚ --------------");
        System.out.println("1) Mostrar lista de trabajadores");
        System.out.println("2) Buscar registro por RUT");
        System.out.println("3) Salir");
    }
}
