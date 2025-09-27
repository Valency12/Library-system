package proyecto;

import proyecto.estructuras.Pila;
import proyecto.estructuras.Cola;
import proyecto.estructuras.Lista;
import proyecto.modelos.Libro;
import proyecto.modelos.Prestamo;
import proyecto.modelos.Usuario;
import proyecto.estructuras.ArbolBinario;
import proyecto.estructuras.ColaPrioridad;
import proyecto.estructuras.TablaHash;
import proyecto.modelos.PrestamoPrioritario; 
import proyecto.util.CalculadoraEstadisticas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase principal que representa el sistema de gestión de biblioteca.
 * Implementa estructuras de datos avanzadas para optimizar las operaciones
 * de préstamo, devolución y búsqueda de libros.
 * 
 * <p>El sistema utiliza múltiples estructuras de datos en paralelo para
 * garantizar un rendimiento óptimo en diferentes escenarios de uso.</p>
 * 
 * @author Valen
 * @version 1.0
 * @since 2023
 * @see Libro
 * @see Prestamo
 * @see Usuario
 */
public class Biblioteca {

    /** Pila para gestionar devoluciones urgentes (LIFO) */
    private Pila<Libro> devolucionesUrgentes;
    
    /** Cola para gestionar solicitudes de préstamo normales (FIFO) */
    private Cola<Prestamo> solicitudesPrestamo;
    
    /** Lista enlazada principal para el catálogo de libros */
    private Lista<Libro> catalogoLibros;

    // Estructuras avanzadas
    /** Tabla hash para búsquedas rápidas O(1) por título */
    private TablaHash<String, Libro> librosPorTitulo;
    
    /** Árbol binario para búsquedas ordenadas O(log n) */
    private ArbolBinario<Libro> arbolPorTitulo;
    
    /** Cola de prioridad para gestionar préstamos por urgencia */
    private ColaPrioridad<PrestamoPrioritario> prestamosPrioritarios;
    
    /** Calculadora para generar estadísticas avanzadas */
    private CalculadoraEstadisticas estadisticas;

    // Constantes para formato
    /** Separador visual para encabezados principales */
    private static final String SEPARADOR = "═".repeat(60);
    
    /** Separador visual para secciones intermedias */
    private static final String SEPARADOR_MEDIO = "─".repeat(60);
    
    /** Separador visual para secciones finas */
    private static final String SEPARADOR_FINO = "─".repeat(40);

    /**
     * Constructor principal que inicializa el sistema de biblioteca.
     * Crea todas las estructuras de datos y popula el sistema con libros iniciales.
     * 
     * <p>El sistema se inicializa con un catálogo predeterminado de libros
     * y estructuras listas para su uso inmediato.</p>
     */
    public Biblioteca() {
        devolucionesUrgentes = new Pila<>();
        solicitudesPrestamo = new Cola<>();
        catalogoLibros = new Lista<>();
        
        librosPorTitulo = new TablaHash<>();
        arbolPorTitulo = new ArbolBinario<>();
        prestamosPrioritarios = new ColaPrioridad<>();
        estadisticas = new CalculadoraEstadisticas();
        
        inicializarSistema();
    }
    
    /**
     * Inicializa el sistema con datos predeterminados y configuración inicial.
     * Agrega libros al catálogo y prepara las estructuras para su uso.
     * 
     * @see #agregarLibroInicial(String, String, String)
     */
    private void inicializarSistema() {
        System.out.println("📚 " + SEPARADOR);
        System.out.println("           INICIALIZANDO SISTEMA DE BIBLIOTECA");
        System.out.println("          ⚡ Ordenamiento por categorías integrado");
        System.out.println(SEPARADOR);
        
        // Agregar libros iniciales con diversas categorías
        agregarLibroInicial("Cien Años de Soledad", "Gabriel García Márquez", "Realismo Mágico");
        agregarLibroInicial("1984", "George Orwell", "Ciencia Ficción");
        agregarLibroInicial("Don Quijote de la Mancha", "Miguel de Cervantes", "Clásico");
        agregarLibroInicial("Cuentos de los Hermanos Grimm", "Hermanos Grimm", "Terror");
        agregarLibroInicial("Viaje al Centro de la Luna", "Julio Verne", "Ciencia Ficción");
        agregarLibroInicial("Cuentos de Barro", "Salarrué", "Realismo");
        agregarLibroInicial("Orgullo y Prejuicio", "Jane Austen", "Romance");
        agregarLibroInicial("Viaje al Centro de la Tierra", "Julio Verne", "Ciencia Ficción");
        agregarLibroInicial("Crimen y Castigo", "Fiódor Dostoyevski", "Drama");
        agregarLibroInicial("Drácula", "Bram Stoker", "Terror");
        agregarLibroInicial("Romeo y Julieta", "William Shakespeare", "Romance");
        agregarLibroInicial("La Metamorfosis", "Franz Kafka", "Drama");
        
        System.out.println("✅ Sistema inicializado con " + catalogoLibros.contarElementos() + " libros");
        System.out.println("🏷️  Ordenamiento por categorías activado");
        System.out.println(SEPARADOR + "\n");
    }
    
    /**
     * Agrega un libro inicial al sistema durante la inicialización.
     * Inserta el libro en todas las estructuras de datos disponibles.
     * 
     * @param titulo el título del libro
     * @param autor el autor del libro
     * @param categoria la categoría del libro
     */
    private void agregarLibroInicial(String titulo, String autor, String categoria) {
        Libro libro = new Libro(titulo, autor, categoria);
        catalogoLibros.insertar(libro);
        librosPorTitulo.insertar(titulo.toLowerCase(), libro);
        arbolPorTitulo.insertar(libro);
        System.out.println("📖 " + titulo + " [" + categoria + "]");
    }

    /**
     * Agrega un nuevo libro al catálogo de la biblioteca.
     * El libro se inserta en todas las estructuras de datos para optimizar
     * las diferentes operaciones de búsqueda y acceso.
     * 
     * @param titulo el título del libro a agregar
     * @param autor el autor del libro
     * @param categoria la categoría del libro
     * @see Libro
     */
    public void agregarLibro(String titulo, String autor, String categoria) {
        Libro libro = new Libro(titulo, autor, categoria);
        
        catalogoLibros.insertar(libro);
        librosPorTitulo.insertar(titulo.toLowerCase(), libro);
        arbolPorTitulo.insertar(libro);
        
        System.out.println("\n" + SEPARADOR_FINO);
        System.out.println("✅ LIBRO AGREGADO EXITOSAMENTE");
        System.out.println(SEPARADOR_FINO);
        System.out.println("📖 Título:  " + titulo);
        System.out.println("👤 Autor:   " + autor);
        System.out.println("🏷️  Categoría: " + categoria);
        System.out.println("⚡ Integrado automáticamente en todas las estructuras");
        System.out.println(SEPARADOR_FINO);
    }

    /**
     * Muestra el catálogo completo de libros ordenado por categorías.
     * Utiliza un algoritmo de ordenamiento personalizado para agrupar
     * los libros por categoría de manera eficiente.
     * 
     * <p>El ordenamiento se realiza usando una versión mejorada del
     * algoritmo Bubble Sort optimizado para este caso específico.</p>
     * 
     * @see #ordenarPorCategoria(List)
     * @see #mostrarLibrosAgrupadosPorCategoria(List)
     */
    public void verCatalogoOrdenado() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("        📚 CATÁLOGO ORDENADO POR CATEGORÍAS");
        System.out.println("           ⚡ Ordenamiento útil para usuarios");
        System.out.println(SEPARADOR);
        
        if (catalogoLibros.estaVacia()) {
            System.out.println("📭 El catálogo está vacío");
            System.out.println(SEPARADOR);
            return;
        }
        
        // 1. Obtener todos los libros
        List<Libro> todosLibros = obtenerTodosLosLibros();
        
        // 2. ORDENAR POR CATEGORÍA usando algoritmo personalizado
        ordenarPorCategoria(todosLibros);
        
        // 3. Mostrar resultados
        System.out.println("📊 Total de libros en el sistema: " + todosLibros.size());
        System.out.println("🏷️  Categorías únicas encontradas: " + contarCategoriasUnicas(todosLibros));
        System.out.println();
        
        mostrarLibrosAgrupadosPorCategoria(todosLibros);
        System.out.println(SEPARADOR);
    }

    /**
     * Ordena una lista de libros por categoría usando un algoritmo de
     * Bubble Sort mejorado con detección de ordenamiento temprano.
     * 
     * @param libros la lista de libros a ordenar
     */
    private void ordenarPorCategoria(List<Libro> libros) {
        int n = libros.size();
        boolean huboIntercambio;
        
        for (int i = 0; i < n - 1; i++) {
            huboIntercambio = false;
            for (int j = 0; j < n - i - 1; j++) {
                // Comparar categorías (orden alfabético)
                String categoriaActual = libros.get(j).getCategoria().toLowerCase();
                String categoriaSiguiente = libros.get(j + 1).getCategoria().toLowerCase();
                
                if (categoriaActual.compareTo(categoriaSiguiente) > 0) {
                    // Intercambiar libros
                    Libro temp = libros.get(j);
                    libros.set(j, libros.get(j + 1));
                    libros.set(j + 1, temp);
                    huboIntercambio = true;
                }
            }
            // Si no hubo intercambios, la lista ya está ordenada
            if (!huboIntercambio) break;
        }
    }

    /**
     * Muestra los libros agrupados por categoría con formato visual mejorado.
     * Incluye estadísticas de cada categoría y resumen final.
     * 
     * @param libros la lista de libros ordenada por categoría
     */
    private void mostrarLibrosAgrupadosPorCategoria(List<Libro> libros) {
        if (libros.isEmpty()) return;
        
        String categoriaActual = libros.get(0).getCategoria();
        int contadorCategoria = 0;
        int contadorGlobal = 1;
        int totalCategorias = 0;
        
        System.out.println("🏷️  CATEGORÍA: " + categoriaActual.toUpperCase());
        System.out.println(SEPARADOR_MEDIO);
        
        for (Libro libro : libros) {
            // Si cambió la categoría, mostrar nueva sección
            if (!libro.getCategoria().equals(categoriaActual)) {
                System.out.println("📖 Total en " + categoriaActual + ": " + contadorCategoria + " libros");
                System.out.println();
                
                categoriaActual = libro.getCategoria();
                contadorCategoria = 0;
                totalCategorias++;
                
                System.out.println("🏷️  CATEGORÍA: " + categoriaActual.toUpperCase());
                System.out.println(SEPARADOR_MEDIO);
            }
            
            System.out.println("[" + contadorGlobal + "] " + libro.getTitulo());
            System.out.println("    👤 " + libro.getAutor());
            
            contadorCategoria++;
            contadorGlobal++;
        }
        
        // Mostrar total de la última categoría
        System.out.println("📖 Total en " + categoriaActual + ": " + contadorCategoria + " libros");
        totalCategorias++;
        
        System.out.println("\n" + SEPARADOR_MEDIO);
        System.out.println("📊 RESUMEN FINAL:");
        System.out.println("• Total de libros: " + (contadorGlobal - 1));
        System.out.println("• Total de categorías: " + totalCategorias);
        System.out.println("• Promedio por categoría: " + 
                          String.format("%.1f", (double)(contadorGlobal - 1) / totalCategorias));
    }

    /**
     * Obtiene todos los libros de la lista principal como una lista estándar.
     * 
     * @return una lista con todos los libros del catálogo
     */
    private List<Libro> obtenerTodosLosLibros() {
        List<Libro> libros = new ArrayList<>();
        proyecto.estructuras.Lista.Nodo<Libro> actual = catalogoLibros.getCabeza();
        while (actual != null) {
            libros.add(actual.dato);
            actual = actual.siguiente;
        }
        return libros;
    }

    /**
     * Cuenta la cantidad de categorías únicas en una lista de libros.
     * Utiliza una tabla hash interna para el conteo eficiente.
     * 
     * @param libros la lista de libros a analizar
     * @return el número de categorías únicas encontradas
     */
    private int contarCategoriasUnicas(List<Libro> libros) {
        Map<String, Boolean> categorias = new HashMap<>();
        for (Libro libro : libros) {
            categorias.put(libro.getCategoria(), true);
        }
        return categorias.size();
    }

    /**
     * Realiza una búsqueda optimizada de libros utilizando múltiples estrategias.
     * Muestra el método de búsqueda utilizado y el tiempo de ejecución.
     * 
     * <p>Estrategias de búsqueda en orden de eficiencia:
     * 1. Tabla Hash (O(1))
     * 2. Árbol Binario (O(log n)) 
     * 3. Búsqueda Lineal (O(n))</p>
     * 
     * @param titulo el título del libro a buscar
     * @see #buscarLibroRapido(String)
     */
    public void buscarLibroOptimizado(String titulo) {
        System.out.println("\n" + SEPARADOR_FINO);
        System.out.println("          🔍 BÚSQUEDA OPTIMIZADA");
        System.out.println("     # Tabla Hash + 🌳 Árbol Binario");
        System.out.println(SEPARADOR_FINO);
        
        long inicio = System.nanoTime();
        
        // 1. Búsqueda en Tabla Hash (O(1))
        Libro libro = librosPorTitulo.buscar(titulo.toLowerCase());
        String metodoUsado = "Tabla Hash # (O(1))";
        
        // 2. Si no encuentra, búsqueda en Árbol Binario (O(log n))
        if (libro == null) {
            Libro libroTemp = new Libro(titulo, "", "");
            libro = arbolPorTitulo.buscar(libroTemp);
            metodoUsado = "Árbol Binario 🌳 (O(log n))";
        }
        
        // 3. Si no encuentra, búsqueda lineal (O(n))
        if (libro == null) {
            libro = buscarLibroPorTitulo(titulo);
            metodoUsado = "Búsqueda Lineal 📊 (O(n))";
        }
        
        long fin = System.nanoTime();
        long tiempo = fin - inicio;
        
        if (libro != null) {
            System.out.println("✅ LIBRO ENCONTRADO");
            System.out.println("📖 Título:    " + libro.getTitulo());
            System.out.println("👤 Autor:     " + libro.getAutor());
            System.out.println("🏷️  Categoría: " + libro.getCategoria());
            System.out.println("⚡ Método:    " + metodoUsado);
            System.out.println("⏱️  Tiempo:    " + tiempo + " nanosegundos");
        } else {
            System.out.println("❌ LIBRO NO ENCONTRADO");
            System.out.println("El libro \"" + titulo + "\" no existe en el catálogo");
        }
        System.out.println(SEPARADOR_FINO);
    }

    /**
     * Registra una nueva solicitud de préstamo en el sistema.
     * Detecta automáticamente la prioridad del usuario y asigna el préstamo
     * a la cola correspondiente.
     * 
     * @param nombreUsuario el nombre del usuario solicitante
     * @param tituloLibro el título del libro a prestar
     * @see PrestamoPrioritario
     * @see #esUsuarioPrioritario(String)
     * @see #calcularPrioridad(String)
     */
    public void registrarPrestamo(String nombreUsuario, String tituloLibro) {
        System.out.println("\n" + SEPARADOR_FINO);
        System.out.println("          📋 REGISTRANDO NUEVO PRÉSTAMO");
        System.out.println(SEPARADOR_FINO);
        
        Libro libroEncontrado = buscarLibroRapido(tituloLibro);
        
        if (libroEncontrado != null) {
            String idUsuario = generarIdUsuario(nombreUsuario);
            Usuario usuario = new Usuario(nombreUsuario, idUsuario);
            
            if (esUsuarioPrioritario(nombreUsuario)) {
                int prioridad = calcularPrioridad(nombreUsuario);
                PrestamoPrioritario prestamo = new PrestamoPrioritario(usuario, libroEncontrado, prioridad);
                prestamosPrioritarios.encolar(prestamo);
                
                System.out.println("🚀 PRÉSTAMO PRIORITARIO REGISTRADO");
                System.out.println("👤 Usuario:    " + nombreUsuario);
                System.out.println("📖 Libro:      " + libroEncontrado.getTitulo());
                System.out.println("🎯 Prioridad:  " + prestamo.getNombrePrioridad());
                System.out.println("📅 Vence:      " + prestamo.getFechaLimite());
            } else {
                Prestamo prestamo = new Prestamo(usuario, libroEncontrado);
                solicitudesPrestamo.enqueue(prestamo);
                
                System.out.println("✅ PRÉSTAMO NORMAL REGISTRADO");
                System.out.println("👤 Usuario: " + nombreUsuario);
                System.out.println("📖 Libro:   " + libroEncontrado.getTitulo());
            }
        } else {
            System.out.println("❌ ERROR: Libro no encontrado");
            System.out.println("El libro \"" + tituloLibro + "\" no existe en el catálogo");
        }
        System.out.println(SEPARADOR_FINO);
    }

    /**
     * Realiza una búsqueda rápida de libros utilizando las estructuras optimizadas.
     * 
     * @param titulo el título del libro a buscar
     * @return el libro encontrado o null si no existe
     * @see #buscarLibroPorTitulo(String)
     */
    private Libro buscarLibroRapido(String titulo) {
        Libro libro = librosPorTitulo.buscar(titulo.toLowerCase());
        if (libro != null) return libro;
        
        Libro libroTemp = new Libro(titulo, "", "");
        libro = arbolPorTitulo.buscar(libroTemp);
        if (libro != null) return libro;
        
        return buscarLibroPorTitulo(titulo);
    }

    /**
     * Realiza una búsqueda lineal de libros en el catálogo principal.
     * 
     * @param titulo el título del libro a buscar
     * @return el libro encontrado o null si no existe
     */
    private Libro buscarLibroPorTitulo(String titulo) {
        proyecto.estructuras.Lista.Nodo<Libro> actual = catalogoLibros.getCabeza();
        while (actual != null) {
            if (actual.dato.getTitulo().equalsIgnoreCase(titulo)) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    /**
     * Atiende la siguiente solicitud de préstamo pendiente.
     * Prioriza los préstamos urgentes sobre los normales.
     * 
     * @see PrestamoPrioritario
     */
    public void atenderPrestamo() {
        System.out.println("\n" + SEPARADOR_FINO);
        System.out.println("          🤝 ATENDIENDO SOLICITUDES");
        System.out.println("     🎯 Sistema de Prioridades Integrado");
        System.out.println(SEPARADOR_FINO);
        
        if (!prestamosPrioritarios.estaVacia()) {
            PrestamoPrioritario prestamo = prestamosPrioritarios.desencolar();
            System.out.println("🚀 ATENDIENDO PRÉSTAMO PRIORITARIO");
            System.out.println("👤 Usuario:    " + prestamo.getUsuario().getNombre());
            System.out.println("📖 Libro:      " + prestamo.getLibro().getTitulo());
            System.out.println("🎯 Prioridad:  " + prestamo.getNombrePrioridad());
            System.out.println("⏰ Días restantes: " + prestamo.diasRestantes());
            System.out.println(SEPARADOR_FINO);
            return;
        }
        
        if (!solicitudesPrestamo.estaVacia()) {
            Prestamo prestamo = solicitudesPrestamo.dequeue();
            System.out.println("✅ ATENDIENDO PRÉSTAMO NORMAL");
            System.out.println("👤 Usuario: " + prestamo.getUsuario().getNombre());
            System.out.println("📖 Libro:   " + prestamo.getLibro().getTitulo());
            System.out.println(SEPARADOR_FINO);
            return;
        }
        
        System.out.println("📭 No hay solicitudes de préstamo pendientes");
        System.out.println(SEPARADOR_FINO);
    }

    /**
     * Registra una devolución urgente de libro.
     * 
     * @param tituloLibro el título del libro devuelto
     */
    public void registrarDevolucion(String tituloLibro) {
        System.out.println("\n" + SEPARADOR_FINO);
        System.out.println("          ↩️ REGISTRANDO DEVOLUCIÓN");
        System.out.println(SEPARADOR_FINO);
        
        Libro libroEncontrado = buscarLibroRapido(tituloLibro);
        if (libroEncontrado != null) {
            devolucionesUrgentes.push(libroEncontrado);
            System.out.println("✅ DEVOLUCIÓN REGISTRADA EXITOSAMENTE");
            System.out.println("📖 Libro: " + libroEncontrado.getTitulo());
            System.out.println("👤 Autor: " + libroEncontrado.getAutor());
        } else {
            Libro libro = new Libro(tituloLibro, "Autor desconocido", "Desconocida");
            devolucionesUrgentes.push(libro);
            System.out.println("⚠️ DEVOLUCIÓN REGISTRADA (LIBRO NO EN CATÁLOGO)");
            System.out.println("📖 Libro: " + tituloLibro);
        }
        System.out.println(SEPARADOR_FINO);
    }

    /**
     * Procesa la última devolución urgente registrada.
     */
    public void procesarDevolucion() {
        System.out.println("\n" + SEPARADOR_FINO);
        System.out.println("          🔄 PROCESANDO DEVOLUCIÓN");
        System.out.println(SEPARADOR_FINO);
        
        if (devolucionesUrgentes.estaVacia()) {
            System.out.println("📭 No hay devoluciones pendientes por procesar");
            System.out.println(SEPARADOR_FINO);
            return;
        }
        
        Libro libro = devolucionesUrgentes.pop();
        System.out.println("✅ DEVOLUCIÓN PROCESADA EXITOSAMENTE");
        System.out.println("📖 Libro:  " + libro.getTitulo());
        System.out.println("👤 Autor:  " + libro.getAutor());
        System.out.println("🏷️  Categoría: " + libro.getCategoria());
        System.out.println(SEPARADOR_FINO);
    }

    /**
     * Muestra un reporte completo del estado actual del sistema.
     * Incluye información del catálogo, préstamos pendientes y devoluciones.
     */
    public void verTodasLasTareas() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("              📊 REPORTE COMPLETO DEL SISTEMA");
        System.out.println("           ⚡ Estructuras Avanzadas en Acción");
        System.out.println(SEPARADOR);
        
        // Catálogo
        System.out.println("\n📚 CATÁLOGO DE LIBROS");
        System.out.println(SEPARADOR_MEDIO);
        if (catalogoLibros.estaVacia()) {
            System.out.println("📭 No hay libros en el catálogo");
        } else {
            System.out.println("Total de libros: " + catalogoLibros.contarElementos());
            System.out.println("🌳 Árbol binario: Optimizado para búsquedas");
            System.out.println("# Tabla hash: Búsquedas instantáneas O(1)");
        }

        // Préstamos
        System.out.println("\n🤝 PRÉSTAMOS PENDIENTES");
        System.out.println(SEPARADOR_MEDIO);
        if (solicitudesPrestamo.estaVacia() && prestamosPrioritarios.estaVacia()) {
            System.out.println("✅ No hay préstamos pendientes");
        } else {
            if (!prestamosPrioritarios.estaVacia()) {
                System.out.println("🚀 Préstamos prioritarios: " + prestamosPrioritarios.tamaño());
            }
            if (!solicitudesPrestamo.estaVacia()) {
                System.out.println("✅ Préstamos normales: Disponibles");
            }
        }

        // Devoluciones
        System.out.println("\n↩️ DEVOLUCIONES PENDIENTES");
        System.out.println(SEPARADOR_MEDIO);
        if (devolucionesUrgentes.estaVacia()) {
            System.out.println("✅ No hay devoluciones pendientes");
        } else {
            System.out.println("Devoluciones por procesar: Disponibles");
        }

        System.out.println("\n" + SEPARADOR);
    }

    /**
     * Genera un reporte estadístico avanzado del sistema.
     * Utiliza métodos recursivos para calcular métricas complejas.
     * 
     * @see CalculadoraEstadisticas#generarReporteCompleto()
     */
    public void generarReporteEstadisticas() {
        System.out.println("\n" + SEPARADOR);
        System.out.println("              📈 REPORTE ESTADÍSTICO AVANZADO");
        System.out.println("           🔄 Recursividad y Algoritmos");
        System.out.println(SEPARADOR);
        estadisticas.generarReporteCompleto();
        System.out.println(SEPARADOR);
    }

    /**
     * Genera un ID único para un usuario basado en su nombre.
     * 
     * @param nombre el nombre del usuario
     * @return un ID único generado para el usuario
     */
    private String generarIdUsuario(String nombre) {
        return "USR" + Math.abs(nombre.hashCode() % 1000);
    }
    
    /**
     * Determina si un usuario tiene prioridad en el sistema.
     * 
     * @param nombreUsuario el nombre del usuario a verificar
     * @return true si el usuario tiene prioridad, false en caso contrario
     */
    private boolean esUsuarioPrioritario(String nombreUsuario) {
        return nombreUsuario.contains("Prof.") || 
               nombreUsuario.contains("Dr.") || 
               nombreUsuario.contains("Investigador") ||
               nombreUsuario.contains("Maestro");
    }
    
    /**
     * Calcula el nivel de prioridad de un usuario.
     * 
     * @param nombreUsuario el nombre del usuario
     * @return el nivel de prioridad (1-4, donde 1 es la máxima prioridad)
     */
    private int calcularPrioridad(String nombreUsuario) {
        if (nombreUsuario.contains("Prof.") || nombreUsuario.contains("Dr.")) return 1;
        if (nombreUsuario.contains("Investigador")) return 2;
        if (nombreUsuario.contains("Est.") || nombreUsuario.contains("Estudiante")) return 3;
        return 4;
    }
}