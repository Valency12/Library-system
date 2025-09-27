package proyecto.util;

import java.util.List;
import proyecto.modelos.Libro; 

/**
 * Clase de utilidades que implementa algoritmos de ordenamiento 
 * especializados para la gestión de {@link Libro} dentro del sistema de biblioteca.
 * <p>
 * Actualmente soporta:
 * <ul>
 *   <li>Ordenamiento por categoría usando el algoritmo <b>MergeSort</b>.</li>
 *   <li>Ordenamiento por título usando el algoritmo <b>QuickSort</b>.</li>
 * </ul>
 * <p>
 * Estos algoritmos permiten organizar las colecciones de libros 
 * de forma eficiente para facilitar búsquedas y consultas.
 * 
 * @author TuNombre
 * @version 1.0
 */
public class AlgoritmosOrdenamiento {
    
    /**
     * Ordena una lista de libros alfabéticamente por categoría usando MergeSort.
     * 
     * @param libros lista de libros a ordenar. 
     *               Si es {@code null} o tiene tamaño menor o igual a 1, no se realiza ninguna acción.
     */
    public static void ordenarPorCategoria(List<Libro> libros) {
        if (libros == null || libros.size() <= 1) {
            return;
        }
        mergeSortPorCategoria(libros, 0, libros.size() - 1);
    }
    
    /**
     * Implementación recursiva de MergeSort para ordenar por categoría.
     * 
     * @param libros    lista de libros a ordenar.
     * @param izquierda índice inicial del subarreglo.
     * @param derecha   índice final del subarreglo.
     */
    private static void mergeSortPorCategoria(List<Libro> libros, int izquierda, int derecha) {
        if (izquierda < derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            
            mergeSortPorCategoria(libros, izquierda, medio);
            mergeSortPorCategoria(libros, medio + 1, derecha);
            
            fusionarPorCategoria(libros, izquierda, medio, derecha);
        }
    }
    
    /**
     * Fusión de sublistas ordenadas para MergeSort por categoría.
     * 
     * @param libros    lista de libros.
     * @param izquierda índice inicial del subarreglo.
     * @param medio     índice medio del subarreglo.
     * @param derecha   índice final del subarreglo.
     */
    private static void fusionarPorCategoria(List<Libro> libros, int izquierda, int medio, int derecha) {
        int n1 = medio - izquierda + 1;
        int n2 = derecha - medio;
        
        Libro[] izquierdaArray = new Libro[n1];
        Libro[] derechaArray = new Libro[n2];
        
        for (int i = 0; i < n1; i++) {
            izquierdaArray[i] = libros.get(izquierda + i);
        }
        for (int j = 0; j < n2; j++) {
            derechaArray[j] = libros.get(medio + 1 + j);
        }
        
        int i = 0, j = 0, k = izquierda;
        
        while (i < n1 && j < n2) {
            int comparacion = izquierdaArray[i].getCategoria()
                    .compareToIgnoreCase(derechaArray[j].getCategoria());
            
            if (comparacion <= 0) {
                libros.set(k, izquierdaArray[i]);
                i++;
            } else {
                libros.set(k, derechaArray[j]);
                j++;
            }
            k++;
        }
        
        while (i < n1) {
            libros.set(k, izquierdaArray[i]);
            i++;
            k++;
        }
        
        while (j < n2) {
            libros.set(k, derechaArray[j]);
            j++;
            k++;
        }
    }
    
    /**
     * Ordena una lista de libros alfabéticamente por título usando QuickSort.
     * 
     * @param libros lista de libros a ordenar. 
     *               Si es {@code null} o tiene tamaño menor o igual a 1, no se realiza ninguna acción.
     */
    public static void ordenarPorTitulo(List<Libro> libros) {
        if (libros == null || libros.size() <= 1) {
            return;
        }
        quickSortPorTitulo(libros, 0, libros.size() - 1);
    }
    
    /**
     * Implementación recursiva de QuickSort para ordenar por título.
     * 
     * @param libros lista de libros.
     * @param inicio índice inicial del subarreglo.
     * @param fin    índice final del subarreglo.
     */
    private static void quickSortPorTitulo(List<Libro> libros, int inicio, int fin) {
        if (inicio < fin) {
            int indicePivote = particionarPorTitulo(libros, inicio, fin);
            quickSortPorTitulo(libros, inicio, indicePivote - 1);
            quickSortPorTitulo(libros, indicePivote + 1, fin);
        }
    }
    
    /**
     * Partición utilizada en QuickSort para ordenar por título.
     * 
     * @param libros lista de libros.
     * @param inicio índice inicial del subarreglo.
     * @param fin    índice final del subarreglo.
     * @return índice del pivote tras la partición.
     */
    private static int particionarPorTitulo(List<Libro> libros, int inicio, int fin) {
        String pivote = libros.get(fin).getTitulo();
        int i = inicio - 1;
        
        for (int j = inicio; j < fin; j++) {
            if (libros.get(j).getTitulo().compareToIgnoreCase(pivote) <= 0) {
                i++;
                intercambiar(libros, i, j);
            }
        }
        
        intercambiar(libros, i + 1, fin);
        return i + 1;
    }
    
    /**
     * Intercambia dos elementos dentro de una lista de libros.
     * 
     * @param libros lista de libros.
     * @param i      índice del primer elemento.
     * @param j      índice del segundo elemento.
     */
    private static void intercambiar(List<Libro> libros, int i, int j) {
        Libro temp = libros.get(i);
        libros.set(i, libros.get(j));
        libros.set(j, temp);
    }
}
