package proyecto;

import java.util.Scanner;

/**
 * Clase principal que gestiona el flujo del sistema de biblioteca.
 * Ofrece un menú interactivo para realizar operaciones sobre el catálogo,
 * préstamos, devoluciones y reportes.
 */
public class Proyecto {

    private Biblioteca biblioteca;
    private Scanner scanner;

    private static final String SEPARADOR = "═".repeat(60);
    private static final String SEPARADOR_MEDIO = "─".repeat(60);

    /**
     * Constructor que inicializa la biblioteca y el scanner para entrada de datos.
     */
    public Proyecto() {
        this.biblioteca = new Biblioteca();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal y gestiona la interacción del usuario
     * hasta que seleccione la opción de salir.
     */
    public void mostrarMenu() {
        int opcion;
        do {
            mostrarEncabezado();
            mostrarOpciones();
            
            System.out.print("\n📋 Seleccione una opción [0-9]: ");
            
            try {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                opcion = -1;
                scanner.nextLine();
            }

            procesarOpcion(opcion);
            
        } while (opcion != 0);
        
        mostrarDespedida();
    }

    /**
     * Muestra el encabezado del sistema en consola.
     */
    private void mostrarEncabezado() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("           🏛️  SISTEMA DE GESTIÓN DE BIBLIOTECA");
        System.out.println("          ⚡ Estructuras Avanzadas Integradas");
        System.out.println(SEPARADOR);
    }

    /**
     * Muestra en consola las opciones disponibles del menú principal.
     */
    private void mostrarOpciones() {
        System.out.println("\n📚 GESTIÓN DE CATÁLOGO:");
        System.out.println(SEPARADOR_MEDIO);
        System.out.println("[1] 📖 Agregar nuevo libro al catálogo");
        System.out.println("[2] 📚 Ver catálogo ordenado por categorías");
        System.out.println("[3] 🔍 Buscar libro (búsqueda optimizada)");
        
        System.out.println("\n🤝 GESTIÓN DE PRÉSTAMOS:");
        System.out.println(SEPARADOR_MEDIO);
        System.out.println("[4] 📋 Registrar nueva solicitud de préstamo");
        System.out.println("[5] 🤝 Atender solicitud de préstamo (con prioridades)");
        
        System.out.println("\n↩️ GESTIÓN DE DEVOLUCIONES:");
        System.out.println(SEPARADOR_MEDIO);
        System.out.println("[6] ↩️ Registrar devolución urgente");
        System.out.println("[7] 🔄 Procesar devolución urgente");
        
        System.out.println("\n📊 REPORTES AVANZADOS:");
        System.out.println(SEPARADOR_MEDIO);
        System.out.println("[8] 📊 Ver reporte completo del sistema");
        System.out.println("[9] 📈 Generar reporte estadístico avanzado");
        
        System.out.println("\n🚪 SALIR:");
        System.out.println(SEPARADOR_MEDIO);
        System.out.println("[0] 🚪 Salir del sistema");
        
        System.out.println("\n💡 Nota: Algoritmos de ordenamiento y búsqueda integrados automáticamente");
    }

    /**
     * Procesa la opción seleccionada por el usuario en el menú.
     *
     * @param opcion número de la opción ingresada por el usuario
     */
    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                agregarLibro();
                break;
            case 2:
                biblioteca.verCatalogoOrdenado();
                break;
            case 3:
                buscarLibro();
                break;
            case 4:
                registrarPrestamo();
                break;
            case 5:
                biblioteca.atenderPrestamo();
                break;
            case 6:
                registrarDevolucion();
                break;
            case 7:
                biblioteca.procesarDevolucion();
                break;
            case 8:
                biblioteca.verTodasLasTareas();
                break;
            case 9:
                biblioteca.generarReporteEstadisticas();
                break;
            case 0:
                System.out.println("\n👋 Saliendo del sistema...");
                break;
            default:
                System.out.println("\n❌ ERROR: Opción inválida. Por favor, seleccione [0-9]");
                System.out.println(SEPARADOR_MEDIO);
        }
        
        if (opcion != 0) {
            System.out.println("\n⏎ Presione ENTER para continuar...");
            scanner.nextLine();
        }
    }

    /**
     * Permite ingresar un nuevo libro solicitando título, autor y categoría.
     */
    private void agregarLibro() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("              📖 AGREGAR NUEVO LIBRO");
        System.out.println(SEPARADOR);
        
        System.out.print("📖 Ingrese el título del libro: ");
        String titulo = scanner.nextLine();
        
        System.out.print("👤 Ingrese el autor del libro: ");
        String autor = scanner.nextLine();
        
        System.out.print("🏷️  Ingrese la categoría del libro: ");
        String categoria = scanner.nextLine();

        biblioteca.agregarLibro(titulo, autor, categoria);
    }

    /**
     * Permite realizar la búsqueda optimizada de un libro por título.
     */
    private void buscarLibro() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("              🔍 BÚSQUEDA OPTIMIZADA");
        System.out.println(SEPARADOR);
        
        System.out.print("📖 Ingrese el título del libro a buscar: ");
        String titulo = scanner.nextLine();

        biblioteca.buscarLibroOptimizado(titulo);
    }

    /**
     * Registra una nueva solicitud de préstamo con el nombre del usuario y el libro.
     */
    private void registrarPrestamo() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("              📋 NUEVO PRÉSTAMO (Sistema de Prioridades)");
        System.out.println(SEPARADOR);
        
        System.out.print("👤 Ingrese el nombre del usuario: ");
        String nombre = scanner.nextLine();
        
        System.out.print("📖 Ingrese el título del libro a prestar: ");
        String libro = scanner.nextLine();

        biblioteca.registrarPrestamo(nombre, libro);
    }

    /**
     * Registra una devolución de libro solicitando el título.
     */
    private void registrarDevolucion() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("              ↩️ REGISTRAR DEVOLUCIÓN");
        System.out.println(SEPARADOR);
        
        System.out.print("📖 Ingrese el título del libro devuelto: ");
        String libro = scanner.nextLine();

        biblioteca.registrarDevolucion(libro);
    }

    /**
     * Muestra un mensaje de despedida al cerrar el sistema.
     */
    private void mostrarDespedida() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("           🎉 ¡GRACIAS POR USAR NUESTRO SISTEMA!");
        System.out.println("     ⚡ Sistema con Estructuras Avanzadas Integradas");
        System.out.println("     🌳 Árboles Binarios • # Tablas Hash • 🔄 Algoritmos");
        System.out.println(SEPARADOR);
        System.out.println("👋 ¡Hasta pronto!");
        System.out.println(SEPARADOR);
    }

    /**
     * Método principal que inicia la aplicación del sistema de biblioteca.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Proyecto app = new Proyecto();
        app.mostrarMenu();
    }
}
