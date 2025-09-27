package proyecto.util;

import java.util.List;

/**
 * Clase de utilidades que implementa diferentes variantes de
 * <b>Búsqueda Binaria</b> para listas ordenadas.
 * <p>
 * Este conjunto de métodos permite realizar búsquedas eficientes con
 * complejidad <code>O(log n)</code>, mejorando el rendimiento en comparación
 * con la búsqueda lineal. 
 * <p>
 * Se incluyen:
 * <ul>
 *   <li>Búsqueda Binaria recursiva.</li>
 *   <li>Búsqueda Binaria iterativa.</li>
 *   <li>Búsqueda de primera y última ocurrencia.</li>
 *   <li>Búsqueda de rango.</li>
 *   <li>Búsqueda del índice de inserción.</li>
 *   <li>Utilidades para verificar existencia y demostraciones de eficiencia.</li>
 * </ul>
 *
 * @author TuNombre
 * @version 1.0
 */
public class BusquedaBinaria {
    
    /**
     * Realiza una búsqueda binaria recursiva en una lista ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada en la que se realizará la búsqueda.
     * @param objetivo elemento a buscar.
     * @return el elemento encontrado o {@code null} si no existe.
     */
    public static <T extends Comparable<T>> T buscarRecursivo(List<T> lista, T objetivo) { ... }
    
    /**
     * Implementación interna de búsqueda binaria recursiva.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a buscar.
     * @param izquierda índice inicial.
     * @param derecha índice final.
     * @return el elemento encontrado o {@code null}.
     */
    private static <T extends Comparable<T>> T buscarRecursivo(List<T> lista, T objetivo, int izquierda, int derecha) { ... }
    
    /**
     * Realiza una búsqueda binaria iterativa en una lista ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a buscar.
     * @return el elemento encontrado o {@code null} si no existe.
     */
    public static <T extends Comparable<T>> T buscarIterativo(List<T> lista, T objetivo) { ... }
    
    /**
     * Encuentra la primera ocurrencia de un elemento en una lista ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a buscar.
     * @return índice de la primera ocurrencia o -1 si no se encuentra.
     */
    public static <T extends Comparable<T>> int encontrarPrimeraOcurrencia(List<T> lista, T objetivo) { ... }
    
    /**
     * Encuentra la última ocurrencia de un elemento en una lista ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a buscar.
     * @return índice de la última ocurrencia o -1 si no se encuentra.
     */
    public static <T extends Comparable<T>> int encontrarUltimaOcurrencia(List<T> lista, T objetivo) { ... }
    
    /**
     * Encuentra el rango de índices (primera y última ocurrencia) de un elemento.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a buscar.
     * @return arreglo con dos posiciones: [índice primera ocurrencia, índice última ocurrencia].
     *         Si no se encuentra, retorna [-1, -1].
     */
    public static <T extends Comparable<T>> int[] encontrarRango(List<T> lista, T objetivo) { ... }
    
    /**
     * Encuentra el índice donde debería insertarse un elemento para mantener la lista ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a insertar.
     * @return índice de inserción.
     */
    public static <T extends Comparable<T>> int encontrarIndiceInsercion(List<T> lista, T objetivo) { ... }
    
    /**
     * Busca un libro dentro de una lista previamente ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param librosOrdenados lista de libros ordenada.
     * @param libroBuscado libro a buscar.
     * @return el libro encontrado o {@code null} si no existe.
     */
    public static <T extends Comparable<T>> T buscarLibroOrdenado(List<T> librosOrdenados, T libroBuscado) { ... }
    
    /**
     * Verifica si un elemento existe en la lista ordenada.
     *
     * @param <T> tipo de elementos que implementen {@link Comparable}.
     * @param lista lista ordenada.
     * @param objetivo elemento a verificar.
     * @return {@code true} si el elemento existe, {@code false} en caso contrario.
     */*
